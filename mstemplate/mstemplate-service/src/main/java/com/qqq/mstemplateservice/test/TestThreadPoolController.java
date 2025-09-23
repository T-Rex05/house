package com.qqq.mstemplateservice.test;

import com.qqq.mstemplateservice.service.ThreadPoolServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("/test/thread")
public class TestThreadPoolController {

    @Autowired
    private ThreadPoolServiceImpl testThreadPoolService;
    @GetMapping("/info")
    public void info() {
        log.info("controller thread-name :{}"
                ,Thread.currentThread().getName());
        testThreadPoolService.info();
    }
}
