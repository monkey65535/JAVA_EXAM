package com.practice.adv.ch18.config;

// TODO E18-2: 加上 @Configuration 与 @ConfigurationProperties(prefix = "sms")，绑定 sms 前缀的配置
public class SmsProperties {

    // 短信签名（配置：sign-name）
    private String signName;

    // 模板编号（配置：template-code）
    private String templateCode;

    public String getSignName() {
        return signName;
    }

    public void setSignName(String signName) {
        this.signName = signName;
    }

    public String getTemplateCode() {
        return templateCode;
    }

    public void setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
    }
}
