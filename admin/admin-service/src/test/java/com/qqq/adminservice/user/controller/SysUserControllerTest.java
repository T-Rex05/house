package com.qqq.adminservice.user.controller;

import com.qqq.adminservice.AdminServiceApplication;
import com.qqq.adminservice.user.domain.dto.SysUserDTO;
import com.qqq.adminservice.user.domain.dto.SysUserListReqDTO;
import com.qqq.adminservice.user.service.ISysUserService;
import com.qqq.commoncore.utils.AESUtil;
import com.qqq.adminservice.user.domain.dto.PasswordLoginDTO;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest(classes = AdminServiceApplication.class)
public class SysUserControllerTest {

    @Resource
    private ISysUserService sysUserService;

    @Test
    @Transactional
    void login() {
        PasswordLoginDTO passwordLoginDTO = new PasswordLoginDTO();
        passwordLoginDTO.setPhone("18888888888");
        passwordLoginDTO.setPassword(AESUtil.encryptHex("123456789"));
        Assertions.assertTrue( sysUserService.login(passwordLoginDTO) != null);
    }

    /**
     * 新增或修改⽤户信息
     */
    @Test
    @Transactional
    void addOrEditUser() {
        SysUserDTO sysUserDTO = new SysUserDTO();
        sysUserDTO.setNickName("bite_hahaha");
        sysUserDTO.setIdentity("platform_admin");
        sysUserDTO.setPhoneNumber("12345678901");
        sysUserDTO.setPassword("123456");
        sysUserDTO.setStatus("enable");
        Long userId = sysUserService.addOrEditUser(sysUserDTO);
        Assertions.assertTrue(userId > 0L);
        sysUserDTO.setUserId(userId);
        sysUserDTO.setNickName("bite_hahahaPlus");
        Assertions.assertTrue( sysUserService.addOrEditUser(sysUserDTO) > 0L);
    }

    /**
     * 查看用户信息
     */
    @Test
    @Transactional
    void getUserList() {
        SysUserDTO sysUserDTO = new SysUserDTO();
        sysUserDTO.setNickName("bite_hahaha");
        sysUserDTO.setIdentity("platform_admin");
        sysUserDTO.setPhoneNumber("12345678901");
        sysUserDTO.setPassword("123456");
        sysUserDTO.setStatus("enable");
        sysUserService.addOrEditUser(sysUserDTO);
        SysUserListReqDTO sysUserListReqDTO = new SysUserListReqDTO();
        sysUserListReqDTO.setPhoneNumber("12345678901");
        Assertions.assertTrue(
                !sysUserService.getUserList(sysUserListReqDTO).isEmpty());
    }
}
