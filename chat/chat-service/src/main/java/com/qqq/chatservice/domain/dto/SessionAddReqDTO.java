package com.qqq.chatservice.domain.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class SessionAddReqDTO implements Serializable {
    /**
     * ⽤户1
     */
    @NotNull(message = "1⽤户id不能为空")
    private Long userId1;
    /**
     * ⽤户2
     */
    @NotNull(message = "2⽤户id不能为空")
    private Long userId2;
}