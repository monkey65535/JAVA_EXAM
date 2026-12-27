package com.practice.adv.ch05.mini;

import org.springframework.stereotype.Component;

@Component
public class TestService {
    public String hello() {
        return "mini-service";
    }
}
