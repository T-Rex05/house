package com.qqq.chatservice.domain.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SessionGetReqDTO {

    @NotNull(message = "⽤⼾1 id不能为空！")
    private Long userId1;
    @NotNull(message = "⽤⼾2 id不能为空！")
    private Long userId2;
}
