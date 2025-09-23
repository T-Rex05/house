package com.qqq.adminservice.config.controller;

import com.qqq.adminapi.config.domain.dto.ArgumentAddReqDTO;
import com.qqq.adminapi.config.domain.dto.ArgumentDTO;
import com.qqq.adminapi.config.domain.dto.ArgumentEditReqDTO;
import com.qqq.adminapi.config.domain.dto.ArgumentListReqDTO;
import com.qqq.adminapi.config.domain.vo.ArgumentVO;
import com.qqq.adminapi.config.feign.ArgumentFeignClient;
import com.qqq.adminservice.config.service.ISysArgumentService;
import com.qqq.commondomain.domain.R;
import com.qqq.commondomain.domain.vo.BasePageVO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 参数服务相关接口
 */
@RestController
@Slf4j
@RequestMapping("/argument")
public class ArgumentController implements ArgumentFeignClient {

    @Resource
    private ISysArgumentService iSysArgumentService;

    /**
     * 新增参数
     * @param argumentAddReqDTO 新增参数请求DTO
     * @return Long
     */
    @PostMapping("/add")
    public R<Long> add(@RequestBody ArgumentAddReqDTO argumentAddReqDTO) {
        return R.ok(iSysArgumentService.add(argumentAddReqDTO));
    }

    /**
     * 参数列表
     * @param argumentListReqDTO 查看参数DTO
     * @return BasePageVO
     */
    @GetMapping("/list")
    public R<BasePageVO<ArgumentVO>> list(@Validated ArgumentListReqDTO argumentListReqDTO) {
        return R.ok(iSysArgumentService.list(argumentListReqDTO));
    }

    /**
     * 编辑参数
     * @param argumentEditReqDTO 编辑参数DTO
     * @return Long
     */
    @PostMapping("/edit")
    public R<Long> edit(@RequestBody ArgumentEditReqDTO argumentEditReqDTO) {
        return R.ok(iSysArgumentService.edit(argumentEditReqDTO));
    }

    /**
     * 根据参数查询参数对象
     * @param configKey 参数键
     * @return 参数对象
     */
    @Override
    public ArgumentDTO getByConfigKey(String configKey) {
        return iSysArgumentService.getByConfigKey(configKey);
    }

    /**
     * 根据多个参数键获取多个参数对象
     * @param configKeys 参数键
     * @return 参数对象
     */
    @Override
    public List<ArgumentDTO> getByConfigKeys(List<String> configKeys) {
        return List.of();
    }
}