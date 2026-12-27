package com.practice.adv.ch18.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConfigValueController {

    // TODO E18-3: 用 @Value("${app.id}") 注入 app.id 配置
    private String appId;

    @GetMapping("/config/value")
    public String value() {
        return appId == null ? "null" : appId;
    }
}
