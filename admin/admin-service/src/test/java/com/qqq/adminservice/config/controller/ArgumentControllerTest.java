package com.qqq.adminservice.config.controller;

import com.qqq.adminapi.config.domain.dto.ArgumentAddReqDTO;
import com.qqq.adminapi.config.domain.dto.ArgumentEditReqDTO;
import com.qqq.adminapi.config.domain.dto.ArgumentListReqDTO;
import com.qqq.adminservice.AdminServiceApplication;
import com.qqq.adminservice.config.service.ISysArgumentService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;

@SpringBootTest(classes = AdminServiceApplication.class)
class ArgumentControllerTest {
    @Resource
    private ISysArgumentService argumentService;

    /**
     * 新增参数
     */
    @Test
    @Transactional
    void add() {
        ArgumentAddReqDTO argumentAddReqDTO = new ArgumentAddReqDTO();
        argumentAddReqDTO.setName("允许上传最多图⽚数");
        argumentAddReqDTO.setValue("9");
        argumentAddReqDTO.setConfigKey("picturesMax");
        Assertions.assertTrue(argumentService.add(argumentAddReqDTO) > 0L);
    }

    /**
     * 参数列表
    */
    @Test
    @Transactional
    void list() {
        ArgumentAddReqDTO argumentAddReqDTO = new ArgumentAddReqDTO();
        argumentAddReqDTO.setName("允许上传最多图⽚数");
        argumentAddReqDTO.setValue("9");
        argumentAddReqDTO.setConfigKey("picturesMax");
        argumentService.add(argumentAddReqDTO);
        ArgumentListReqDTO argumentListReqDTO = new ArgumentListReqDTO();
        argumentListReqDTO.setConfigKey("picturesMax");
        Assertions.assertTrue(!argumentService.list(argumentListReqDTO).getList().isEmpty());
        argumentListReqDTO.setConfigKey("picturesMaxPlus");
        Assertions.assertTrue(argumentService.list(argumentListReqDTO).getList().isEmpty());
    }

    /**
     * 编辑参数
     */
    @Test
    @Transactional
    void edit() {
        ArgumentAddReqDTO argumentAddReqDTO = new ArgumentAddReqDTO();
        argumentAddReqDTO.setName("允许上传最多图⽚数");
        argumentAddReqDTO.setValue("9");
        argumentAddReqDTO.setConfigKey("picturesMax");
        argumentService.add(argumentAddReqDTO);
        ArgumentEditReqDTO argumentEditReqDTO = new ArgumentEditReqDTO();
        argumentEditReqDTO.setConfigKey("picturesMax");
        argumentEditReqDTO.setValue("10");
        Assertions.assertTrue(argumentService.edit(argumentEditReqDTO) > 0L);
    }

    /**
     * 根据参数查询参数对象
     */
    @Test
    @Transactional
    void getByConfigKey() {
        ArgumentAddReqDTO argumentAddReqDTO = new ArgumentAddReqDTO();
        argumentAddReqDTO.setName("允许上传最多图⽚数");
        argumentAddReqDTO.setValue("9");
        argumentAddReqDTO.setConfigKey("picturesMax");
        argumentService.add(argumentAddReqDTO);
        Assertions.assertTrue(argumentService.getByConfigKey("picturesMax").getValue()
                .equals("9"));
    }

    /**
     * 根据多个参数键获取多个参数对象
     */
    @Test
    @Transactional
    void getByConfigKeys() {
        ArgumentAddReqDTO argumentAddReqDTO = new ArgumentAddReqDTO();
        argumentAddReqDTO.setName("允许上传最多图⽚数");
        argumentAddReqDTO.setValue("9");
        argumentAddReqDTO.setConfigKey("picturesMax");
        argumentService.add(argumentAddReqDTO);
        argumentAddReqDTO.setName("允许上传⽂件⼤⼩");
        argumentAddReqDTO.setValue("10");
        argumentAddReqDTO.setConfigKey("fileMax");
        argumentService.add(argumentAddReqDTO);
        Assertions.assertTrue(argumentService.getByConfigKeys(Arrays.asList("picturesMax", "fileMax")).size() == 2);
    }
}
