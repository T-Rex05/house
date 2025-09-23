package com.qqq.fileservice.domain.vo;

import lombok.Data;

@Data
public class SignVO {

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
