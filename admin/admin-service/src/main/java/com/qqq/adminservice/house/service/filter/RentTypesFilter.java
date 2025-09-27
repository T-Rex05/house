package com.qqq.adminservice.house.service.filter;

import com.qqq.adminapi.house.domain.dto.SearchHouseListReqDTO;
import com.qqq.adminservice.house.domain.dto.HouseDTO;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

/**
 * 出租类型策略
 */
@Component
public class RentTypesFilter implements IHouseFilter{
    @Override
    public Boolean filter(HouseDTO houseDTO, SearchHouseListReqDTO reqDTO) {
        return CollectionUtils.isEmpty(reqDTO.getRentTypes())
                || reqDTO.getRentTypes().contains(houseDTO.getRentType());
    }
}
