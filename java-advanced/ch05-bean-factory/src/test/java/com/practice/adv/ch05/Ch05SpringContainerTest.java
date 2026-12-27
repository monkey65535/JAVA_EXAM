package com.practice.adv.ch05;

import com.practice.adv.ch05.mini.TestService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 对照：真实的 Spring IoC 容器同样把 Bean 创建、缓存成单例并完成依赖注入。
 */
@SpringBootTest(classes = Application.class)
class Ch05SpringContainerTest {

    @Autowired
    private ApplicationContext ctx;

    @Test
    void e05_5_spring_container_manages_singleton_beans() {
        assertTrue(ctx.containsBean("testService"), "Spring 容器里应扫描到 @Component 的 TestService");
        assertSame(ctx.getBean(TestService.class), ctx.getBean(TestService.class),
                "Spring 容器默认以单例方式管理 Bean");
    }
}
