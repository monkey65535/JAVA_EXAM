package com.practice.adv.ch12.web;

import com.practice.adv.ch12.core.annotation.ApiMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoController {

    @ApiMethod(name = "查询用户", description = "按 ID 查询用户")
    @GetMapping("/user/{id}")
    public String user(@PathVariable Integer id) {
        return "user:" + id;
    }

    @GetMapping("/skip")
    public String skip() {
        return "skip";
    }

    @GetMapping("/boom")
    public String boom() {
        throw new IllegalStateException("boom");
    }
}
