package com.practice.adv.ch06.service;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {
    public String hello() {
        return "greeting";
    }
}
