package com.qqq.chatservice.domain.vo;

import com.qqq.adminapi.appuser.domain.vo.AppUserVO;
import lombok.Data;

@Data
public class SessionAddResVO {
    private Long sessionId;
    private AppUserVO loginUser;
    private AppUserVO otherUser;
}