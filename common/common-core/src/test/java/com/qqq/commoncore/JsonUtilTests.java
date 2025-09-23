package com.qqq.commoncore;

import ch.qos.logback.core.util.TimeUtil;
import com.qqq.commoncore.domain.TestUser;
import com.qqq.commoncore.utils.JsonUtil;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Date;

public class JsonUtilTests {

    @Test
    public void timeConstants(){
        TestUser user = new TestUser();
        user.setTime(new Date());
        user.setLocalDateTime(LocalDateTime.now());
        System.out.println(JsonUtil.obj2string(user));


    }
}
