package com.practice.adv.ch06.config;

import io.swagger.v3.oas.models.OpenAPI;

// TODO E06-1: 标记为配置类
public class Knife4jConfig {

    // TODO E06-2: 用 @Bean 注册 OpenAPI 实例：
    //   title = "Study项目接口文档"，version = "1.0.0"，description = "提供...系统接口"
    public OpenAPI customOpenAPI() {
        return null;
    }
}
