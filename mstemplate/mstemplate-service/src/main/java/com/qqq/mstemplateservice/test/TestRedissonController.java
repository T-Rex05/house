package com.qqq.mstemplateservice.test;

import com.qqq.commonredis.service.RedisService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@RestController
@Slf4j
@RequestMapping("/test/redisson")
public class TestRedissonController {

    @Autowired
    private RedisService redisService;

    //1.锁未设置有效时间，万一释放锁不成功就会一直卡死
    //2.减库操作时非原子，先减数再存入，如果在try中因网络问题失败但是finally肯定会执行
    //3.A线程释放了B线程的锁，A超时时间已经过了，但是当B线程释放锁时A锁释放刚好执行
    //4.解锁逻辑是非原子操作，先取数据再比较再删除，这种非原子操作，即使有分布式锁，在极端情况下（如锁过期、Redis 命令执行延迟），
    // 线程 B 仍可能读到线程 A 未提交的“旧数据”，导致两个线程基于同一个库存值扣减，最终超卖
    //5.锁的有效时间很难设置一个合理有效的时间   看门狗

    @PostMapping("/delStock")
    public String delStock(){
        //获取库存
        String proKey = "proKey";
        String uuid = UUID.randomUUID().toString();//唯一  作为身份标识
        Boolean save = redisService.setCacheObjectIfAbsent(proKey,uuid,30, TimeUnit.SECONDS);
        if(!save){
            return "unlock";//未获取锁
        }
        try {
            //获取库存
            String stockKey = "stock";
            Integer stock = redisService.getCacheObject(stockKey, Integer.class);
            if(stock <= 0){
                return "error"; //秒杀失败
            }
            stock--;
            redisService.setCacheObject(stockKey, stock);
        }finally {
            if(uuid.equals(redisService.getCacheObject(proKey,String.class))){
                redisService.deleteObject(proKey);
            }

        }

        return "ok";//秒杀成功
    }
}
