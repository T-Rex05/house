package com.qqq.adminservice.user.controller;

import com.qqq.adminapi.appuser.domain.dto.UserEditReqDTO;
import com.qqq.adminservice.AdminServiceApplication;
import com.qqq.adminservice.user.service.IAppUserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;

@SpringBootTest(classes = AdminServiceApplication.class)
public class AppUserCOntrollerTest {

    @Autowired
    private IAppUserService appUserService;
    @Autowired
    private IAppUserService iAppUserService;

    @Test
    @Transactional
    void registerByOpenId(){
        String openId = "212121221";
        Assertions.assertTrue(appUserService.registerByOpenId(openId) != null);
    }

    @Test
    void findByPhone(){
        String phone = "18888888888";
        Assertions.assertTrue(appUserService.findByPhone(phone) != null);
    }

    @Test
    void registerByphone(){
        String phone = "18888888888";
        Assertions.assertTrue(appUserService.registerByPhone(phone) != null);
    }


    @Test
    void edit(){
        UserEditReqDTO userEditReqDTO = new UserEditReqDTO();
        userEditReqDTO.setUserId(10000004L);
        userEditReqDTO.setNickName("李四");
        iAppUserService.edit(userEditReqDTO);
    }

    @Test
    void list(){
        Assertions.assertTrue(appUserService.findById(10000002L) != null);
        Assertions.assertTrue(appUserService.getUserList(Arrays.asList(10000002L,100000003L))!= null);

    }
}
