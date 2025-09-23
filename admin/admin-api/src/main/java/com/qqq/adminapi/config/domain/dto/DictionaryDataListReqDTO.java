package com.qqq.adminapi.config.domain.dto;

import com.qqq.commondomain.domain.dto.BasePageReqDTO;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DictionaryDataListReqDTO extends BasePageReqDTO {
    /**
     * 字典类型业务主键
     */
    @NotBlank(message = "字典类型键名不能为空")
    private String typeKey;

    /**
     * 字典数据值
     */
    private String value;
}