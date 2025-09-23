package com.qqq.adminservice.config.service;

import com.qqq.adminapi.config.domain.dto.ArgumentAddReqDTO;
import com.qqq.adminapi.config.domain.dto.ArgumentDTO;
import com.qqq.adminapi.config.domain.dto.ArgumentEditReqDTO;
import com.qqq.adminapi.config.domain.dto.ArgumentListReqDTO;
import com.qqq.adminapi.config.domain.vo.ArgumentVO;
import com.qqq.commondomain.domain.vo.BasePageVO;

import java.util.List;

/**
 * 参数服务相关接口
 */
public interface ISysArgumentService {

    /**
     * 新增参数
     * @param argumentAddReqDTO 新增参数请求DTO
     * @return Long
     */
    public Long add(ArgumentAddReqDTO argumentAddReqDTO);

    /**
     * 参数列表
     * @param argumentListReqDTO 查看参数DTO
     * @return BasePageVO
     */
    BasePageVO<ArgumentVO> list(ArgumentListReqDTO argumentListReqDTO);

    /**
     * 编辑参数
     * @param argumentEditReqDTO 编辑参数DTO
     * @return Long
     */
    Long edit(ArgumentEditReqDTO argumentEditReqDTO);

    /**
     * 根据参数查询参数对象
     * @param configKey 参数键
     * @return 参数对象
     */
    ArgumentDTO getByConfigKey(String configKey);

    /**
     * 根据多个参数键获取多个参数对象
     * @param configKeys 参数键
     * @return 参数对象
     */
    List<ArgumentDTO> getByConfigKeys(List<String> configKeys);
}
