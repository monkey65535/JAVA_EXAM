package com.practice.adv.ch04.service;

import org.springframework.stereotype.Service;

@Service
public class TestService {
    public String hello() {
        return "service-hello";
    }
}
