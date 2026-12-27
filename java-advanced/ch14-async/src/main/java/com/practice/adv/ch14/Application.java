package com.practice.adv.ch14;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// TODO E14-1: 加上 @EnableAsync 开启异步任务支持（需要 import org.springframework.scheduling.annotation.EnableAsync）
@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
