package com.qqq.adminapi.config.domain.vo;

import lombok.Data;

/**
 * 编辑字典数据
 */
@Data
public class DictionaryTypeVO {
    /**、
     * 字典类型id
     */
    private Long id;

    /**
     * 字典类型键
     */
    private String typeKey;

    /**
     * 字典类型值
     */
    private String value;

    /**
     * 备注
     */
    private String remark;

    /**
     * 状态
     */
    private Integer status;
}