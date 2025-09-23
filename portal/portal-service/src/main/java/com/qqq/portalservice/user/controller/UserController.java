package com.qqq.portalservice.user.controller;

import com.qqq.adminapi.appuser.domain.dto.UserEditReqDTO;
import com.qqq.commondomain.domain.R;
import com.qqq.commondomain.domain.dto.TokenDTO;
import com.qqq.commondomain.domain.vo.TokenVO;
import com.qqq.portalservice.user.domain.dto.CodeLoginDTO;
import com.qqq.portalservice.user.domain.dto.WechatLoginDTO;
import com.qqq.portalservice.user.domain.vo.UserVO;
import com.qqq.portalservice.user.service.IUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 门户程序用户入口
 */
@RequestMapping("/user")
@RestController
@Slf4j
public class UserController {

    @Autowired
    private IUserService userService;

    /**
     * 微信登录
     *
     * @param wechatLoginDTO 微信登录信息
     * @return token信息
     */
    @PostMapping("/login/wechat")
    public R<TokenVO> login(@Validated @RequestBody WechatLoginDTO wechatLoginDTO) {
        TokenDTO tokenDTO = userService.login(wechatLoginDTO);
        return R.ok(tokenDTO.convertToVO());
    }

    /**
     * 发送手机验证码
     * @param phone 手机号
     * @return 验证码
     */
    @GetMapping("/send_code")
    public R<String> sendCode(String phone) {
        return R.ok(userService.sendCode(phone));
    }

    /**
     * 验证码登录
     *
     * @param codeLoginDTO 验证码登录信息
     * @return token信息
     */
    @PostMapping("/login/code")
    public R<TokenVO> login(@Validated @RequestBody CodeLoginDTO codeLoginDTO)
    {
        // 用户登录，获取登录token
        TokenDTO tokenDTO = userService.login(codeLoginDTO);
        return R.ok(tokenDTO.convertToVO());
    }

    /**
     * 修改⽤户信息
     * @param userEditReqDTO ⽤户编辑DTO
     * @return void
     */
    @PostMapping("/edit")
    public R<Void> edit(@Validated @RequestBody UserEditReqDTO userEditReqDTO)
    {
        userService.edit(userEditReqDTO);
        return R.ok();
    }

    /**
     * 获取⽤户登录信息
     *
     * @return ⽤户信息
     */
    @GetMapping("/login_info/get")
    public R<UserVO> getLoginUser() {
        return R.ok(userService.getLoginUser().convertToVO());
    }

    /**
     * 退出登录
     * @return
     */
    @DeleteMapping("/logout")
    public R<?> logout() {
        userService.logout();
        return R.ok();
    }
}
