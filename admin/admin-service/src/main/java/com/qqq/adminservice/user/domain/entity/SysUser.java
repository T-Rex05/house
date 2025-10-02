package com.qqq.adminservice.user.domain.entity;

import com.qqq.commoncore.domain.entity.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 系统用户对象 sys_user
 */
@Data
@EqualsAndHashCode(callSuper=true)//用于生成类的equal和hashcode方法
public class SysUser extends BaseDO {

    /**
     * ⽤户昵称
     */
    private String nickName;

    /**
     * 手机号码
     */
    private String phoneNumber;

    /**
     * 密码
     */
    private String password;

    /**
     * 身份
     */
    private String identity;

    /**
     * 状态
     */
    private String status;

    /**
     * 备注
     */
    private String remark;

}
