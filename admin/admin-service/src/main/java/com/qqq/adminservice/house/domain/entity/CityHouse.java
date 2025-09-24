package com.qqq.adminservice.house.domain.entity;

import com.qqq.commoncore.domain.entity.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=true)
public class CityHouse extends BaseDO {
    private Long cityId;
    private String cityName;
    private Long houseId;
}