package com.qqq.chatservice.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.qqq.adminapi.appuser.domain.dto.AppUserDTO;
import com.qqq.adminapi.appuser.domain.vo.AppUserVO;
import com.qqq.adminapi.appuser.feign.AppUserFeignClient;
import com.qqq.chatservice.domain.dto.*;
import com.qqq.chatservice.domain.entity.Session;
import com.qqq.chatservice.domain.vo.MessageVO;
import com.qqq.chatservice.domain.vo.SessionAddResVO;
import com.qqq.chatservice.domain.vo.SessionGetResVO;
import com.qqq.chatservice.mapper.SessionMapper;
import com.qqq.chatservice.service.ChatCacheService;
import com.qqq.chatservice.service.ISessionService;
import com.qqq.commondomain.domain.R;
import com.qqq.commondomain.domain.ResultCode;
import com.qqq.commondomain.exception.ServiceException;
import com.qqq.commonsecurity.service.TokenService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
@Slf4j
public class SessionServiceImpl implements ISessionService {

    @Autowired
    private SessionMapper sessionMapper;
    @Autowired
    private ChatCacheService chatCacheService;
    @Autowired
    private TokenService tokenService;
    @Autowired
    private AppUserFeignClient appUserFeignClient;


    @Override
    public SessionAddResVO add(SessionAddReqDTO sessionAddReqDTO) {
        Long loginUserId = tokenService.getLoginUser().getUserId();
        Long userId1 = sessionAddReqDTO.getUserId1();
        Long userId2 = sessionAddReqDTO.getUserId2();

        // 确保 userId1 总是较⼩的 ID，这样可以避免重复的会话
        boolean isSwapped = userId1 > userId2;
        if (isSwapped) {
            Long temp = userId1;
            userId1 = userId2;
            userId2 = temp;
        }

        // 校验是否存在会话：排序之后只⽤查询⼀次即可
        Session session = sessionMapper.selectOne(new
                LambdaQueryWrapper<Session>()
                        .eq(Session::getUserId1, userId1)
                        .eq(Session::getUserId2, userId2));
        if (null != session) {
            log.info("会话已存在，⽆法创建! sessionId:{}", session.getId());
            // 不能抛异常，前端可能本地存储过期
            // throw new ServiceException("会话已存在，⽆法创建!");

            // 查缓存，返回内容
            SessionAddResVO resVO = new SessionAddResVO();
            SessionStatusDetailDTO sessionStatusDetailDTO =
                    chatCacheService.getSessionStatusDetailByCache(session.getId());
            assert null != sessionStatusDetailDTO;
            resVO.setSessionId(sessionStatusDetailDTO.getSessionId());
            resVO.setLoginUser(sessionStatusDetailDTO.getFromUser(loginUserId).getUser()
                    .convertToVO());
            resVO.setOtherUser(sessionStatusDetailDTO.getToUser(loginUserId).getUser()
                    .convertToVO());
            return resVO;
        }

        // 不存在，新增。
        // 规则：确保 userId1 总是较⼩的 ID
        session = new Session();
        session.setUserId1(userId1);
        session.setUserId2(userId2);
        sessionMapper.insert(session);

        // 缓存会话状态详细信息：主要缓存⽤户信息
        R<List<AppUserVO>> result =
                appUserFeignClient.list(Arrays.asList(userId1, userId2));
        if (null == result
                || result.getCode() != ResultCode.SUCCESS.getCode()
                || CollectionUtils.isEmpty(result.getData())) {
            log.error("构建消息对象失败，原因是查询咨询⽤户信息失败！userId1:{}," +
                    "userId2:{}", session.getUserId1(), session.getUserId2());
            throw new ServiceException("构建消息对象失败，原因是查询咨询⽤户信息失败！");
        }

        // 结果转换
        Map<Long, AppUserDTO> userMap = result.getData()
                .stream()
                .map(appUserVO -> {
                    AppUserDTO appUserDTO = new AppUserDTO();
                    BeanUtils.copyProperties(appUserVO, appUserDTO);
                    return appUserDTO;
                }).collect(Collectors.toMap(AppUserDTO::getUserId,
                        Function.identity()));

        SessionStatusDetailDTO sessionStatusDetailDTO = new SessionStatusDetailDTO();
        sessionStatusDetailDTO.setSessionId(session.getId());
        
        SessionStatusDetailDTO.UserInfo user1 = new SessionStatusDetailDTO.UserInfo();
        user1.setUser(userMap.get(userId1));
        sessionStatusDetailDTO.setUser1(user1);

        SessionStatusDetailDTO.UserInfo user2 = new SessionStatusDetailDTO.UserInfo();
        user2.setUser(userMap.get(userId2));
        sessionStatusDetailDTO.setUser2(user2);

        chatCacheService.cacheSessionStatusDetail(session.getId(),
                sessionStatusDetailDTO);

        // 构造返回
        SessionAddResVO resVO = new SessionAddResVO();
        resVO.setSessionId(session.getId());
        resVO.setLoginUser(sessionStatusDetailDTO.getFromUser(loginUserId).getUser()
                .convertToVO());
        resVO.setOtherUser(sessionStatusDetailDTO.getToUser(loginUserId).getUser()
                .convertToVO());
        return resVO;
    }


    @Override
    public List<SessionGetResVO> list(SessionListReqDTO sessionListReqDTO) {
        return List.of();
    }

    @Override
    public Boolean hasHouse(SessionHouseReqDTO sessionHouseReqDTO) {
        return null;
    }


    @Override
    public SessionGetResVO get(SessionGetReqDTO sessionGetReqDTO) {
        SessionGetResVO resVO = new SessionGetResVO();

        // 排序俩用户id
        Long userId1 = sessionGetReqDTO.getUserId1();
        Long userId2 = sessionGetReqDTO.getUserId2();
        // 确保 uid1 总是较小的 ID,这样可以避免重复的会话
        boolean isSwapped = userId1 > userId2;
        if (isSwapped) {
            Long temp = userId1;
            userId1 = userId2;
            userId2 = temp;
        }

        // 校验会话是否存在
        Session session = sessionMapper.selectOne(
                new LambdaQueryWrapper<Session>()
                        .eq(Session::getUserId1, userId1)
                        .eq(Session::getUserId2, userId2));

        // 不存在，返回空
        if (null == session) {
            return resVO;
        }


        // 存在，查缓存，构造返回
        SessionStatusDetailDTO sessionDTO = chatCacheService.getSessionDTOByCache(session.getId());
        if (null == sessionDTO) {
            throw new ServiceException("聊天会话id不一致");
        }

        resVO.setSessionId(session.getId());
        if (null != sessionDTO.getLastMessageDTO()) {
            MessageVO messageVO = new MessageVO();
            BeanUtils.copyProperties(sessionDTO.getLastMessageDTO(), messageVO);
            resVO.setLastMessageVO(messageVO);
        }
        if (null != sessionDTO.getLastSessionTime()) {
            resVO.setLastSessionTime(sessionDTO.getLastSessionTime());
        }
        // 未浏览数：当前登录用户未浏览对方用户的消息数，存在自己的用户信息中
        Long loginUserId = tokenService.getLoginUser().getUserId();
        resVO.setNotVisitedCount(
                sessionDTO.getFromUser(loginUserId).getNotVisitedCount());
        resVO.setOtherUser(
                sessionDTO.getToUser(loginUserId).getUser().convertToVO());
        return resVO;

    }
}
