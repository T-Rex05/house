package com.qqq.chatservice.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.qqq.commoncore.domain.entity.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("session")
public class Session extends BaseDO {
    /**
     * ⽤户1
     */
    private Long userId1;
    /**
     * ⽤户2
     */
    private Long userId2;
}
