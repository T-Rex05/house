package com.qqq.chatservice.service;

import com.qqq.chatservice.domain.dto.SessionAddReqDTO;
import com.qqq.chatservice.domain.dto.SessionGetReqDTO;
import com.qqq.chatservice.domain.dto.SessionHouseReqDTO;
import com.qqq.chatservice.domain.dto.SessionListReqDTO;
import com.qqq.chatservice.domain.vo.SessionAddResVO;
import com.qqq.chatservice.domain.vo.SessionGetResVO;

import java.util.List;

public interface ISessionService {

    /**
     * 新增咨询会话
     * 如果存在，返回会话信息
     *
     * @param sessionAddReqDTO
     * @return
     */
    SessionAddResVO add(SessionAddReqDTO sessionAddReqDTO);

    /**
     * 查询俩用户的会话信息
     *
     * @param sessionGetReqDTO
     * @return
     */
    SessionGetResVO get(SessionGetReqDTO sessionGetReqDTO);

    /**
     * 获取会话列表
     *
     * @param sessionListReqDTO
     * @return
     */
    List<SessionGetResVO> list(SessionListReqDTO sessionListReqDTO);

    /**
     * 判断会话中是否聊过某房源
     *
     * @param sessionHouseReqDTO
     * @return
     */
    Boolean hasHouse(SessionHouseReqDTO sessionHouseReqDTO);
}