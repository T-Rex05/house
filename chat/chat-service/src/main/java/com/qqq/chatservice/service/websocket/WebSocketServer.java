package com.qqq.chatservice.service.websocket;

import com.qqq.chatservice.config.ServerEncoder;
import com.qqq.chatservice.config.WebSocketConfig;
import com.qqq.commondomain.constants.SecurityConstants;
import com.qqq.commondomain.domain.ResultCode;
import com.qqq.commondomain.domain.dto.LoginUserDTO;
import com.qqq.commondomain.exception.ServiceException;
import com.qqq.commonsecurity.service.TokenService;
import com.qqq.commonsecurity.utils.SecurityUtil;
import jakarta.websocket.*;
import jakarta.websocket.server.ServerEndpoint;
import jodd.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 服务器端的Endpoint
 */
@ServerEndpoint(value = "/websocket",
        configurator = WebSocketConfig.class,
        encoders = {ServerEncoder.class})
@Component
@Slf4j
public class WebSocketServer {
    
    /**
     * 与某个客户端的连接会话，需要通过它来给客户端发送数据
     */
    private Session session;
    
    /**
     * 接收userId
     */
    private Long userId;
    
    /**
     * 存放每个客户端对应的MyWebSocket对象。
     */
    private static ConcurrentHashMap<Long, WebSocketServer> webSocketSet = new ConcurrentHashMap<>();
    
// 注意这里没有使用 @Autowired 或 @Resource
// 因为 WebSocket 是通过调用 getEndpointInstance方法（ServerEndpointConfig.Configurator类中的方法）来获取每个连接对应调用的对象，
// ⽽ getEndpointInstance方法 默认是通过直接通过反射构造的，⽽不是从spring容器获取连接对象，导致类中的像 @Resource 这类注解无法⽣效
    private static TokenService tokenService;
    // 将 @Autowired 应用于类的方法上。
// 当类实例化时，Spring 容器会自动解析这些方法的参数类型，并为这些参数找到与其类型匹配的 Bean 实例，然后调用这些方法并注⼊参数。
// 需要注意的是，通过 @Autowired 注解实现依赖注⼊时，如果在 Spring 容器中找不到与某个依赖类型匹配的 Bean 实例（或者找到多个，但没有明确的优先级），那么 Spring 将抛出异常。
// 除⾮将该注解的 required 属性设置为 false，这样在找不到匹配的 Bean 时，框架将不会抛出异常。
    @Autowired
    public void setTokenService(TokenService tokenService) {
        WebSocketServer.tokenService = tokenService;
    }
    
    /**
     * 连接建⽴成功调用的方法
     */
    @OnOpen
    public void onOpen(Session session) throws IOException {
        try {
            // 获取 token
            String token = (String)
                    session.getUserProperties().get(SecurityConstants.AUTHENTICATION);
            token = SecurityUtil.replaceTokenPrefix(token);

            if (StringUtil.isEmpty(token)) {
                throw new ServiceException("没有传token！", ResultCode.INVALID_PARA.getCode());
            }

            LoginUserDTO loginUserDTO = tokenService.getLoginUser(token);
            if (null == loginUserDTO || null == loginUserDTO.getUserId()) {
                throw new ServiceException("用户token有误！", ResultCode.INVALID_PARA.getCode());
            }

            this.userId = loginUserDTO.getUserId();
            this.session = session;

            //加⼊set中
            webSocketSet.put(userId, this);
            log.info("用户"+userId+"已经连接");
        } catch (Exception e) {
            log.error("连接出现异常, 关闭连接！", e);
            session.close();
        }
    }
    
    /**
     * 连接关闭调用的方法
     */
    @OnClose
    public void onClose() throws IOException {
        // 从set中删除
        if (userId != null && webSocketSet.containsKey(userId)) {
            webSocketSet.remove(userId);
        }
        log.info("用户"+userId+"已经关闭连接");
    }
    
    @OnError
    public void onError(Session session, Throwable error) {
        log.error("用户{}发⽣错误", userId, error);
    }
}

