package com.qqq.adminapi.config.domain.dto;

import com.qqq.commondomain.domain.dto.BasePageReqDTO;
import lombok.Data;

/**
 * 查看参数DTO
 */
@Data
public class ArgumentListReqDTO extends BasePageReqDTO {
    /**
     * 参数值
     */
    private String name;
    /**
     * 参数键
     */
    private String configKey;
}