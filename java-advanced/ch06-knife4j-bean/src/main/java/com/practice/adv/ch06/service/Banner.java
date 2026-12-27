package com.practice.adv.ch06.service;

public class Banner {

    private final GreetingService greetingService;

    public Banner(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    public String text() {
        return "banner:" + (greetingService == null ? "null" : greetingService.hello());
    }
}
