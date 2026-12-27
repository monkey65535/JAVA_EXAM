package com.practice.adv.ch04.web;

import com.practice.adv.ch04.service.TestService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SetterController {

    private TestService testService;

    // TODO E04-2: 在 setter 方法上加 @Autowired（或 @Resource），让容器调用它完成注入
    public void setTestService(TestService testService) {
        this.testService = testService;
    }

    @GetMapping("/setter")
    public String setter() {
        return testService == null ? "null" : testService.hello();
    }
}
