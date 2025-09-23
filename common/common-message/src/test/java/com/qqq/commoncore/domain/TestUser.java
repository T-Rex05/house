package com.qqq.commoncore.domain;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class TestUser {
    private String name;
    private Date time;
    private LocalDateTime localDateTime;
}
