package com.qqq.adminapi.appuser.domain.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * C端用户VO
 */
@Data
public class AppUserVO implements Serializable {
    /**
     * ⽤户id
     */
    private Long userId;
    /**
     * ⽤户昵称
     */
    private String nickName;
    /**
     * ⼿机号
     */
    private String phoneNumber;
    /**
     * ⽤户头像
     */
    private String avatar;
    /**
     * openId
     */
    private String openId;
}