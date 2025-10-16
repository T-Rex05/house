package com.qqq.portalservice.city.service;

import com.qqq.portalservice.city.domain.vo.CityPageVO;


public interface ICityService {

    /**
     * 获取热门城市与全城市列表
     *
     * @return
     */
    CityPageVO getCityPage();

}
