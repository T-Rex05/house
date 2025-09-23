package com.qqq.mstemplateservice.test;

import com.qqq.commondomain.domain.R;
import com.qqq.commonredis.service.RedisService;
import com.qqq.mstemplateservice.domain.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("/test/redis")
public class TestRedisController {

    @Autowired
    private RedisService redisService;

    @PostMapping("/add")
    public R<Void> add(){
        User user = new User();
        user.setName("qqq");
        user.setAge(18);
        redisService.setCacheObject("test",user);
        return R.ok();
    }

    @GetMapping("/get")
    public R<Void> get(){
        String str = redisService.getCacheObject("test",String.class);
        log.info(str);
        return R.ok();
    }

}
