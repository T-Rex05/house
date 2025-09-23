package com.qqq.fileservice.domain.dto;

import lombok.Data;

@Data
public class SignDTO {

    /**
     * 签名
     */
    private String signature;
    /**
     * 派⽣密钥的参数集
     */
    private String xOSSCredential;
    /**
     * 请求的时间
     */
    private String xOSSDate;
    /**
     * 策略
     */
    private String policy;
    /**
     * 上传地址
     */
    private String host;
    /**
     * 路径前缀
     */
    private String pathPrefix;
}
