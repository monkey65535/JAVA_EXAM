package com.practice.adv.ch13.config;

import com.practice.adv.ch13.interceptor.OrderInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class OrderWebConfig implements WebMvcConfigurer {

    private final OrderInterceptor orderInterceptor;

    public OrderWebConfig(OrderInterceptor orderInterceptor) {
        this.orderInterceptor = orderInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // TODO E13-3: 注册 orderInterceptor，拦截 /**，order(1)
    }
}
