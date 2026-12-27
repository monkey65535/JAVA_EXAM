package com.practice.adv.ch11.web;

import com.practice.adv.ch11.trace.CallCounter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoController {

    private final CallCounter counter;

    public DemoController(CallCounter counter) {
        this.counter = counter;
    }

    @GetMapping("/hello")
    public String hello() {
        counter.increment();
        return "hello";
    }
}
