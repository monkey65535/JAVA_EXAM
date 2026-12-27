package com.practice.adv.ch06.config;

import com.practice.adv.ch06.service.Banner;
import com.practice.adv.ch06.service.GreetingService;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    // TODO E06-3: 加上 @Bean，并给方法加上 GreetingService 参数（工厂方法参数会被自动注入），
    //             返回 new Banner(greetingService)
    public Banner banner() {
        return new Banner(null);
    }
}
