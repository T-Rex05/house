package com.qqq.chatservice.domain.vo;

import com.qqq.adminapi.appuser.domain.vo.AppUserVO;
import lombok.Data;

@Data
public class SessionGetResVO {
    /**
     * 会话Id
     */
    private Long sessionId;
    /**
     * 最后⼀条消息信息
     */
    private MessageVO lastMessageVO;
    /**
     * 最后会话时间
     */
    private Long lastSessionTime;
    /**
     * 消息未浏览数
     */
    private Integer notVisitedCount;
    /**
     * 对⽅信息
     */
    private AppUserVO otherUser;
}