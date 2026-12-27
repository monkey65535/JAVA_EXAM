package com.practice.adv.ch04.config;

import com.practice.adv.ch04.service.OrderService;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceConfig {

    // TODO E04-4: 给方法加上 @Bean，并给方法加上 TestService 参数（工厂方法参数会被自动注入），
    //             返回 new OrderService(testService)
    public OrderService orderService() {
        return new OrderService(null);
    }
}
