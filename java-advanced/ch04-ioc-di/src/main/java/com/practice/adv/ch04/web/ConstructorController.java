package com.practice.adv.ch04.web;

import com.practice.adv.ch04.service.TestService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConstructorController {

    private final TestService testService;

    // TODO E04-3: 给构造方法加上 TestService 参数并赋值（只有一个构造方法时 @Autowired 可省略）
    public ConstructorController() {
        this.testService = null;
    }

    @GetMapping("/constructor")
    public String constructor() {
        return testService == null ? "null" : testService.hello();
    }
}
