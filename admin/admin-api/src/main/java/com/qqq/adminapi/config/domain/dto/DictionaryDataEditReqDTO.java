package com.qqq.adminapi.config.domain.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DictionaryDataEditReqDTO {
    /**
     * 字典数据键名         查询需要字典类型业务逐渐，编辑不需要是因为  编辑的前置操作是查询
     */
    @NotBlank(message = "字典数据键名不能为空")
    private String dataKey;

    /**
     * 字典数据值
     */
    @NotBlank(message = "字典数据不能为空")
    private String value;

    private String remark;

    private Integer sort;
}