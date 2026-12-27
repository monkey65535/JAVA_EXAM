package com.practice.adv.ch04.web;

import com.practice.adv.ch04.service.TestService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FieldController {

    // TODO E04-1: 在字段上加 @Resource 注入 TestService（不要自己 new）
    private TestService testService;

    @GetMapping("/field")
    public String field() {
        return testService == null ? "null" : testService.hello();
    }
}
