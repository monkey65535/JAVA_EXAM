package com.practice.adv.ch10.service;

import org.springframework.stereotype.Service;

@Service
public class DemoService {

    public String work(String name) {
        return "work:" + name;
    }

    public void boom() {
        throw new IllegalStateException("boom");
    }
}
