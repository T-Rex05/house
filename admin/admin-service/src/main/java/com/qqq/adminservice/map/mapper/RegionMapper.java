package com.qqq.adminservice.map.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qqq.adminservice.map.domain.entity.SysRegion;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * sys_region表的mapper
 */
@Mapper
public interface RegionMapper extends BaseMapper<SysRegion> {
    /**
     * 获取全量区域信息
     * @return
     */
    List<SysRegion> selectAllRegion();

}
