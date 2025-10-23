package com.qqq.chatservice;


import com.qqq.adminapi.appuser.feign.AppUserFeignClient;
import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.amqp.RabbitAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 应用程序启动类
 */
@Slf4j
@MapperScan("com.qqq.**.mapper")
//@EnableFeignClients(basePackageClasses= {AppUserFeignClient.class})
@EnableFeignClients(basePackages = {"com.qqq.**.feign"})
@SpringBootApplication
public class ChatServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ChatServiceApplication.class, args);
        log.info("咨询服务服务启动成功");
    }
}

