package com.qqq.adminservice.map.controller;

import com.qqq.adminapi.map.domain.dto.LocationReqDTO;
import com.qqq.adminapi.map.domain.dto.PlaceSearchReqDTO;
import com.qqq.adminapi.map.domain.vo.RegionCityVO;
import com.qqq.adminapi.map.domain.vo.RegionVO;
import com.qqq.adminapi.map.domain.vo.SearchPoiVO;
import com.qqq.adminapi.map.feign.MapFeignClient;
import com.qqq.adminservice.map.domain.dto.RegionCityDTO;
import com.qqq.adminservice.map.domain.dto.SearchPoiDTO;
import com.qqq.adminservice.map.domain.dto.SysRegionDTO;
import com.qqq.adminservice.map.service.IMapService;
import com.qqq.commoncore.domain.dto.BasePageDTO;
import com.qqq.commoncore.utils.BeanCopyUtil;
import com.qqq.commondomain.domain.R;
import com.qqq.commondomain.domain.dto.BasePageReqDTO;
import com.qqq.commondomain.domain.vo.BasePageVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 地图相关控制器类
 */
@RestController
@Slf4j
public class MapController implements MapFeignClient {

    @Autowired
    private IMapService mapService;
    /**
     * 城市列表查询
     * @return 城市列表信息
     */
    @Override
    public R<List<RegionVO>> getCityList() {
        log.info("controller层--------------");
        List<SysRegionDTO> regionDTOS = mapService.getCityList();
        List<RegionVO> result = BeanCopyUtil.copyListProperties(regionDTOS,RegionVO::new);
        return R.ok(result);
    }

    /**
     * 城市拼音归类查询
     * @return 城市字母与城市列表的哈希
     */
    @Override
    public R<Map<String, List<RegionVO>>> getCityPylist() {
        Map<String,List<RegionVO>> result = new LinkedHashMap<>();
        Map<String,List<SysRegionDTO>> pinyinList = mapService.getCityPylist();
        for (Map.Entry<String,List<SysRegionDTO>> region : pinyinList.entrySet()) {
            result.put(region.getKey(),BeanCopyUtil.copyListProperties(region.getValue(),RegionVO::new));
        }
        return R.ok(result);
    }

    /**
     * 根据父级区域ID获取子集区域列表
     * @param parentId 父级区域ID
     * @return 子集区域列表
     */
    @Override
    public R<List<RegionVO>> regionChildren(Long parentId) {
        List<SysRegionDTO> regionDTOS = mapService.getRegionChildren(parentId);
        List<RegionVO> result = BeanCopyUtil.copyListProperties(regionDTOS,RegionVO::new);
        return R.ok(result);
    }

    /**
     * 获取热门城市列表
     * @return 城市列表
     */
    @Override
    public R<List<RegionVO>> getHotCityList() {
        List<SysRegionDTO> hotCityList = mapService.getHotCityList();
        List<RegionVO> result = BeanCopyUtil.copyListProperties(hotCityList, RegionVO::new);
        return R.ok(result);
    }

    /**
     * 根据地点搜索
     * @param placeSearchReqDTO 搜索条件
     * @return 搜索结果
     */
    @Override
    public R<BasePageVO<SearchPoiVO>> searchSuggestOnMap(PlaceSearchReqDTO placeSearchReqDTO) {
        BasePageDTO<SearchPoiDTO> basePageReqDTO = mapService.searchSuggestOnMap(placeSearchReqDTO);
        BasePageVO<SearchPoiVO> result = new BasePageVO<>();
        BeanCopyUtil.copyProperties(basePageReqDTO,result);
        return R.ok(result);
    }

    /**
     * 根据经纬度来定位城市
     * @param locationReqDTO 经纬度信息
     * @return 城市信息
     */
    @Override
    public R<RegionCityVO> locateCityByLocation(LocationReqDTO locationReqDTO) {
        RegionCityDTO regionCityDTO = mapService.getCityByLocation(locationReqDTO);
        RegionCityVO result = new RegionCityVO();
        BeanCopyUtil.copyProperties(regionCityDTO,result);
        return R.ok(result);
    }
}
