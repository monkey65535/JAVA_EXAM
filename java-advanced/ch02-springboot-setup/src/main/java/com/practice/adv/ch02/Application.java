package com.practice.adv.ch02;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// TODO E02-1: 给启动类加上 @SpringBootApplication 注解（标记这是一个 Spring Boot 应用）
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
