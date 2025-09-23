package com.qqq.adminservice.user.controller;

import com.qqq.adminapi.appuser.domain.dto.AppUserDTO;
import com.qqq.adminapi.appuser.domain.dto.AppUserListReqDTO;
import com.qqq.adminapi.appuser.domain.vo.AppUserVO;
import com.qqq.adminapi.appuser.feign.AppUserFeignClient;
import com.qqq.adminapi.appuser.domain.dto.UserEditReqDTO;
import com.qqq.adminservice.user.service.IAppUserService;
import com.qqq.commoncore.domain.dto.BasePageDTO;
import com.qqq.commondomain.domain.R;
import com.qqq.commondomain.domain.vo.BasePageVO;
import com.qqq.commondomain.exception.ServiceException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * C端用户相关接口实现
 */
@RestController
@RequestMapping("/app_user")
public class AppUserController implements AppUserFeignClient {

    @Autowired
    private IAppUserService appUserService;

    /**
     * 根据openId查询⽤户信息
     *
     * @param openId ⽤户微信ID
     * @return C端⽤户VO
     */
    @Override
    public R<AppUserVO> findByOpenId(@RequestParam String openId) {
        AppUserDTO appUserDTO = appUserService.findByOpenId(openId);
        return null == appUserDTO ? R.ok() : R.ok(appUserDTO.convertToVO());
    }


    /**
     * 微信注册
     * @param openId ⽤户微信ID
     * @return C端⽤户VO
     */
    @Override
    public R<AppUserVO> registerByOpenId(@RequestParam String openId) {
        AppUserDTO appUserDTO = appUserService.registerByOpenId(openId);
        if (null == appUserDTO) {
            throw new ServiceException("注册失败");
        }
        return R.ok(appUserDTO.convertToVO());
    }

    /**
     * 根据phone查询⽤户信息
     * @param phoneNumber ⽤户手机号
     * @return C端⽤户VO
     */
    @Override
    public R<AppUserVO> findByPhone(@RequestParam String phoneNumber) {
        AppUserDTO appUserDTO = appUserService.findByPhone(phoneNumber);
        return null == appUserDTO ? R.ok() : R.ok(appUserDTO.convertToVO());
    }

    /**
     * 手机号注册
     * @param phoneNumber ⽤户手机号
     * @return C端⽤户VO
     */
    @Override
    public R<AppUserVO> registerByPhone(String phoneNumber) {
        AppUserDTO appUserDTO = appUserService.registerByPhone(phoneNumber);
        if (null == appUserDTO) {
            throw new ServiceException("注册失败");
        }
        return R.ok(appUserDTO.convertToVO());
    }

    /**
     * 编辑⽤户
     * @param userEditReqDTO ⽤户编辑DTO
     * @return void类型
     */
    @Override
    public R<Void> edit(@Validated @RequestBody UserEditReqDTO userEditReqDTO)
    {
        appUserService.edit(userEditReqDTO);
        return R.ok();
    }

    /**
     * 根据userId查询⽤户信息
     *
     * @param userId ⽤户ID
     * @return C端⽤户VO
     */
    @Override
    public R<AppUserVO> findById(@RequestParam Long userId) {
        AppUserDTO appUserDTO = appUserService.findById(userId);
        return null == appUserDTO ? R.ok() : R.ok(appUserDTO.convertToVO());
    }

    /**
     * 批量查询⽤户列表
     *
     * @param userIds ⽤户ID列表
     * @return C端⽤户VO列表
     */
    @Override
    public R<List<AppUserVO>> list(@RequestBody List<Long> userIds) {
        List<AppUserDTO> appUserDTOS = appUserService.getUserList(userIds);
        return R.ok(appUserDTOS.stream()
                .filter(Objects::nonNull)
                .map(AppUserDTO::convertToVO)
                .collect(Collectors.toList()));
    }

    /**
     * 查询C端用户
     * @param appUserListReqDTO 查询C端用户DTO
     * @return C端用户分页结果
     */
    @PostMapping("/list/search")
    public R<BasePageVO<AppUserVO>> list(@RequestBody AppUserListReqDTO appUserListReqDTO) {
        BasePageDTO<AppUserDTO> appUserDTOList =
                appUserService.getUserList(appUserListReqDTO);
        BasePageVO<AppUserVO> result = new BasePageVO<>();
        BeanUtils.copyProperties(appUserDTOList, result);
        return R.ok(result);
    }
}