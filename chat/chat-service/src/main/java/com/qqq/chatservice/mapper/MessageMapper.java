package com.qqq.chatservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qqq.chatservice.domain.entity.Message;
import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface MessageMapper extends BaseMapper<Message> {
}
