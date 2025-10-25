package com.qqq.chatservice.service.mq;

import com.qqq.chatservice.config.RabbitMqConfig;
import com.qqq.chatservice.domain.dto.MessageSendReqDTO;
import com.qqq.chatservice.domain.dto.WebSocketDTO;
import com.qqq.chatservice.domain.enums.WebSocketDataTypeEnum;
import com.qqq.chatservice.service.websocket.WebSocketServer;
import com.qqq.commoncore.utils.JsonUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.*;
import org.springframework.stereotype.Component;

/**
 * 推送消息给目标用户
 */
@Component
@Slf4j
@RabbitListener(bindings = {@QueueBinding(value = @Queue(), exchange = @Exchange(value = RabbitMqConfig.EXCHANGE_NAME, type = ExchangeTypes.FANOUT))})
public class MessageForwardConsume {

    @RabbitHandler
    public void process(MessageSendReqDTO messageSendReqDTO) {
        try {
            WebSocketDTO<String> webSocketDTO = new WebSocketDTO<>();
            webSocketDTO.setType(WebSocketDataTypeEnum.CHAT.getType());
            webSocketDTO.setData(JsonUtil.obj2string(messageSendReqDTO));
            // 支持消息丢弃：判断当前服务器是否维护了目标用户连接
            WebSocketServer.sendMessage(messageSendReqDTO.getToId(),webSocketDTO);
        } catch (Exception e) {
            log.error("聊天消息转发失败:{}", JsonUtil.obj2string(messageSendReqDTO), e);
        }
    }


}
