package com.qqq.mstemplateservice.domain;

import lombok.Data;

import java.io.Serializable;

@Data
public class User implements Serializable {//表示该类的对象可以被转换为字节序列（用于存储或传输）
                                           //没有这个接口，尝试序列化会抛出 NotSerializableException
    private String name;

    private int age;
}
