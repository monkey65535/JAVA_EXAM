package com.practice.adv.ch04.service;

public class OrderService {

    private final TestService testService;

    public OrderService(TestService testService) {
        this.testService = testService;
    }

    public String placeOrder() {
        return "order-by-" + (testService == null ? "null" : testService.hello());
    }
}
