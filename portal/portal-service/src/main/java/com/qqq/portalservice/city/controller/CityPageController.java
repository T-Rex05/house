package com.qqq.portalservice.city.controller;

import com.qqq.commondomain.domain.R;
import com.qqq.portalservice.city.domain.vo.CityPageVO;
import com.qqq.portalservice.city.service.ICityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/citypage")
public class CityPageController {

    @Autowired
    private ICityService cityService;

    /**
     * 查询热门城市与全城市列表
     */
    @GetMapping("/get/nologin")
    public R<CityPageVO> cityPage() {
        return R.ok(cityService.getCityPage());
    }

}
