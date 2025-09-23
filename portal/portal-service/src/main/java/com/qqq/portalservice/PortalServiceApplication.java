package com.qqq.portalservice;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 应用程序启动类
 */
@Slf4j
@SpringBootApplication
@MapperScan("com.qqq.**.mapper")
@EnableFeignClients(basePackages = {"com.qqq.**.feign"})
public class PortalServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(PortalServiceApplication.class, args);
        log.info("门户服务启动成功");
    }
}
