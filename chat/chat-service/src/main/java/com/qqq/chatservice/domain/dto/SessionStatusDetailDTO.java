package com.qqq.chatservice.domain.dto;

import com.qqq.adminapi.appuser.domain.dto.AppUserDTO;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.util.HashSet;
import java.util.Set;

@Data
@Slf4j
public class SessionStatusDetailDTO {
    /**
     * 会话id
     */
    private Long sessionId;
    /**
     * ⽤户1 信息
     */
    private UserInfo user1;
    /**
     * ⽤户2 信息
     */
    private UserInfo user2;
    /**
     * 会话最后时间(毫秒时间戳)
     */
    private Long lastSessionTime;
    /**
     * 聊过的房源id列表
     */
    private Set<Long> houseIds = new HashSet<>();
    /**
     * 最后⼀条消息
     */
    private MessageDTO lastMessageDTO;

    /**
     * 根据当前登录⽤户返回发送⽅⽤户信息
     *
     * @param loginUserId
     * @return
     */
    public UserInfo getFromUser(Long loginUserId) {
        if (null == loginUserId) {
            log.error("根据登录的⽤户id获取会话中发送⽅信息失败，原因：登录的⽤户id不存在！");
            return null;
        }
        if (null == user1 || null == user1.getUser()
                || null == user2 || null == user2.getUser()) {
            log.error("根据登录的⽤户id获取会话中发送⽅信息失败，原因：⽤户信息不存在！");
            return null;
        }
        return loginUserId.equals(user1.getUser().getUserId()) ? user1 :
                user2;
    }

    /**
     * 根据当前登录⽤户返回发送⽅⽤户信息
     *
     * @param loginUserId
     * @return
     */
    public UserInfo getToUser(Long loginUserId) {
        if (null == loginUserId) {
            log.error("根据登录的⽤户id获取会话中发送⽅信息失败，原因：登录的⽤户id不存在！");
            return null;
        }
        if (null == user1 || null == user1.getUser()
                || null == user2 || null == user2.getUser()) {
            log.error("根据登录的⽤户id获取会话中发送⽅信息失败，原因：⽤户信息不存在！");
            return null;
        }
        return loginUserId.equals(user1.getUser().getUserId()) ? user2 :
                user1;
    }

    @Data
    public static class UserInfo {
        /**
         * ⽤户信息
         */
        private AppUserDTO user;
        /**
         * 该⽤户消息未浏览数
         */
        private Integer notVisitedCount = 0;
    }
}
