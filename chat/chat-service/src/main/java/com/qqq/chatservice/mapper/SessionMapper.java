package com.qqq.chatservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qqq.chatservice.domain.entity.Session;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SessionMapper extends BaseMapper<Session> {
}
