package com.practice.adv.ch05.mini;

import org.springframework.beans.factory.annotation.Autowired;

public class TestController {

    @Autowired
    private TestService testService;

    public String hello() {
        return "controller:" + (testService == null ? "null" : testService.hello());
    }

    public TestService getTestService() {
        return testService;
    }
}
