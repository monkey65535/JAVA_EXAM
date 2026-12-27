package com.practice.adv.ch22;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
// mapper 接口在哪里就扫描哪个包（对应文档的 @MapperScan("com.study.dao")）
@MapperScan("com.practice.adv.ch22.dao")
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
