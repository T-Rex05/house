package com.qqq.adminservice.user.domain.vo;

import com.qqq.commondomain.domain.vo.LoginUserVO;
import lombok.Data;

/**
 * B端⽤户登录VO
 */
@Data
public class SysUserLoginVO extends LoginUserVO {
    /**
     * 昵称
     */
    private String nickName;
    /**
     * 身份
     */
    private String identity;
    /**
     * 状态
     */
    private String status;
}
