package com.qqq.adminapi.appuser.domain.dto;

import com.qqq.commondomain.domain.dto.BasePageReqDTO;
import lombok.Data;

/**
 * 查询c端用户DTO
 */
@Data
public class AppUserListReqDTO extends BasePageReqDTO {
    /**
     * ⽤户id
     */
    private Long userId;
    /**
     * 手机号
     */
    private String phoneNumber;
    /**
     * 昵称
     */
    private String nickName;
    /**
     * openId
     */
    private String openId;
}
