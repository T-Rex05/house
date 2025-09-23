package com.qqq.adminapi.config.feign;

import com.qqq.adminapi.config.domain.dto.ArgumentDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * 参数服务相关远程调用
 */
@FeignClient(contextId = "argumentFeignClient", value = "admin", path = "/argument")
public interface ArgumentFeignClient {

    /**
     * 根据参数查询参数对象
     * @param configKey 参数键
     * @return 参数对象
     */
    @PostMapping("/key")
    ArgumentDTO getByConfigKey(@RequestBody String configKey);

    /**
     * 根据多个参数键获取多个参数对象
     * @param configKeys 参数键
     * @return 参数对象
     */
    @PostMapping("/keys")
    List<ArgumentDTO> getByConfigKeys(@RequestBody List<String> configKeys);
}