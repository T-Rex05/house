package com.qqq.adminservice.house.service.filter;

import com.qqq.adminapi.house.domain.dto.SearchHouseListReqDTO;
import com.qqq.adminservice.house.domain.dto.HouseDTO;
import com.qqq.adminservice.house.domain.enums.HouseStatusEnum;
import org.springframework.stereotype.Component;


@Component
public class StatusFilter implements IHouseFilter{
    @Override
    public Boolean filter(HouseDTO houseDTO, SearchHouseListReqDTO reqDTO) {
        return houseDTO.getStatus().equalsIgnoreCase(HouseStatusEnum.UP.name());
    }
}
