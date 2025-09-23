package com.qqq.adminservice.user.domain.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 查询B端用户DTO
 */
@Data
public class SysUserListReqDTO implements Serializable {
    /**
     * ⽤户id
     */
    private Long userId;
    /**
     * ⼿机号
     */
    private String phoneNumber;
    /**
     * 状态
     */
    private String status;
}
