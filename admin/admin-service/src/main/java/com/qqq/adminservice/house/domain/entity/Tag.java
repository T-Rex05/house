package com.qqq.adminservice.house.domain.entity;

import com.qqq.commoncore.domain.entity.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=true)
public class Tag extends BaseDO {
    private String tagCode;
    private String tagName;
}