package com.qqq.adminapi.appuser.domain.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

/**
 * ⽤户编辑DTO
 */
@Data
public class UserEditReqDTO implements Serializable {

    /**
     * ⽤户id
     */
    @NotNull(message = "⽤户id不能为空")
    private Long userId;
    /**
     * ⽤户昵称
     */
    private String nickName;
    /**
     * ⽤户头像
     */
    private String avatar;
}
