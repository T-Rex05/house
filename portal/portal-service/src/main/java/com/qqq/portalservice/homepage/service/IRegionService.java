package com.qqq.portalservice.homepage.service;

import com.qqq.portalservice.homepage.domain.dto.CityDescDTO;

import java.util.List;


public interface IRegionService {

    List<CityDescDTO> regionChildren(Long parentId);

}
