package com.qqq.adminservice.house.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qqq.adminservice.house.domain.dto.HouseDescDTO;
import com.qqq.adminservice.house.domain.dto.HouseListReqDTO;
import com.qqq.adminservice.house.domain.entity.House;
import org.apache.ibatis.annotations.Mapper;


import java.util.List;

@Mapper
public interface HouseMapper extends BaseMapper<House> {

    Long selectCountWithStatus(HouseListReqDTO houseListReqDTO);

    List<HouseDescDTO> selectPageWithStatus(HouseListReqDTO houseListReqDTO);
}
