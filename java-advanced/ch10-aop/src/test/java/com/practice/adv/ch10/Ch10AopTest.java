package com.practice.adv.ch10;

import com.practice.adv.ch10.aspect.LogAspect;
import com.practice.adv.ch10.service.DemoService;
import com.practice.adv.ch10.trace.TraceRecorder;
import com.practice.adv.ch10.web.OtherBean;
import org.aspectj.lang.annotation.Aspect;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.core.annotation.Order;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class Ch10AopTest {

    @Autowired
    private ApplicationContext ctx;

    @Autowired
    private TraceRecorder recorder;

    @BeforeEach
    void clearRecorder() {
        recorder.clear();
    }

    @Test
    void e10_1_to_e10_3_advices_should_wrap_service_method() {
        String result = ctx.getBean(DemoService.class).work("tom");
        assertEquals("work:tom", result, "环绕通知应返回目标方法的返回值");
        assertEquals(List.of("around-before", "before", "after", "around-after"), recorder.events(),
                "通知执行顺序应为：around-before -> before -> after -> around-after");
    }

    @Test
    void e10_4_after_throwing_should_run_on_exception() {
        assertThrows(RuntimeException.class, () -> ctx.getBean(DemoService.class).boom());
        List<String> events = recorder.events();
        assertTrue(events.contains("throwing:boom"), "异常通知应记录 throwing:boom，实际: " + events);
        assertTrue(events.contains("before"), "前置通知应执行，实际: " + events);
        assertTrue(events.contains("after"), "@After 在方法异常时也应执行，实际: " + events);
        assertFalse(events.contains("around-after"), "方法抛异常时不应执行 around-after，实际: " + events);
    }

    @Test
    void e10_5_pointcut_should_only_match_service_package() {
        ctx.getBean(OtherBean.class).helper();
        assertTrue(recorder.events().isEmpty(),
                "切点 execution(public * com.practice.adv.ch10.service.*.*(..)) 不应匹配 web 包，实际: " + recorder.events());
    }

    @Test
    void e10_6_aspect_metadata_should_be_present() {
        assertNotNull(LogAspect.class.getAnnotation(Aspect.class), "LogAspect 上应有 @Aspect");
        Order order = LogAspect.class.getAnnotation(Order.class);
        assertNotNull(order, "LogAspect 上应有 @Order");
        assertEquals(2, order.value());
    }
}
