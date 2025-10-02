package com.qqq.adminservice.user.domain.entity;

import com.qqq.commoncore.domain.entity.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * C端用户表对应的实体类
 */
@Data
@EqualsAndHashCode(callSuper=true)
public class AppUser extends BaseDO {
    /**
     * ⽤户昵称
     */
    private String nickName;
    /**
     * 手机号码
     */
    private String phoneNumber;
    /**
     * ⽤户头像
     */
    private String avatar;
    /**
     * 微信openId
     */
    private String openId;
}