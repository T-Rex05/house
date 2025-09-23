package com.qqq.mstemplateservice.test;

import com.qqq.commondomain.domain.R;
import com.qqq.mstemplateservice.domain.MessageDTO;
import com.qqq.mstemplateservice.rabbit.Producer;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("/test/rabbit")
public class TestRabbitController {

    @Autowired
    private Producer producer;

    @PostMapping("/send")
    public R<Void> send(){
        MessageDTO messageDTO = new MessageDTO();
        messageDTO.setType("系统");
        messageDTO.setDesc("请您尽快完成系统升级");
        producer.produceMsg(messageDTO);
        return R.ok();
    }
}
