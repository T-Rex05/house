package com.qqq.portalservice.house.service;

import com.qqq.portalservice.house.domain.vo.HouseDataVO;


public interface IHouseService {

    /**
     * 查询房源详细信息
     *
     * @param houseId
     * @return
     */
    HouseDataVO houseDetail(Long houseId);
}
