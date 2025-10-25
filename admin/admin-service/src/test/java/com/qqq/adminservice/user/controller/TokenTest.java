package com.qqq.adminservice.user.controller;

import cn.hutool.crypto.digest.DigestUtil;
import com.qqq.adminservice.AdminServiceApplication;
import com.qqq.commoncore.utils.AESUtil;
import com.qqq.commondomain.domain.dto.LoginUserDTO;
import com.qqq.commonsecurity.service.TokenService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = AdminServiceApplication.class)
public class TokenTest {

    @Autowired
    private TokenService tokenService;

    @Test
    void tokenTest() {
        LoginUserDTO loginUserDTO = new LoginUserDTO();
        loginUserDTO.setUserId(100L);
        loginUserDTO.setUserName("zhangSan");
        loginUserDTO.setUserFrom("sys");
        tokenService.createToken(loginUserDTO);
    }

    @Test
    void aesTest() {
        // 手机号可以明文传输，但不能明文存储
        String phoneNumber = "18888888888";
        System.out.println(AESUtil.encryptHex(phoneNumber));//e64c5f44dc95e4ca77d99136ea2c88c6 存储
        // 密码不能明文传输，也不能明文存储
        String password = "123456789";
        System.out.println(AESUtil.encryptHex(password)); //f10bd64cefdb5cf15e2f2adb5f8dfbc3 传输
        System.out.println(DigestUtil.sha256Hex(password)); //15e2b0d3c33891ebb0f1ef609ec419420c20e320ce94c65fbc8c3312448eb225 存储（不可逆）
    }
}