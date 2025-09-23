package com.qqq.adminservice.user.domain.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * B端用户查询VO
 */
@Data
public class SysUserVO implements Serializable {
    /**
     * B端⼈员id
     */
    private Long userId;
    /**
     * ⾝份
     */
    private String identity;
    /**
     * ⼿机号
     */
    private String phoneNumber;
    /**
     * 昵称
     */
    private String nickName;
    /**
     * 状态
     */
    private String status;
    /**
     * 备注
     */
    private String remark;
}
