package com.practice.adv.ch14;

import com.practice.adv.ch14.service.AsyncOrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;

import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class Ch14AsyncTest {

    @Autowired
    private AsyncOrderService service;

    @Test
    void e14_1_application_should_enable_async() {
        assertNotNull(Application.class.getAnnotation(EnableAsync.class),
                "E14-1: 启动类上需要 @EnableAsync 注解");
    }

    @Test
    void e14_2_send_email_async_should_run_in_async_thread() throws Exception {
        String callerThread = Thread.currentThread().getName();
        String asyncThread = service.sendEmailAsync().get(5, TimeUnit.SECONDS);
        assertNotEquals(callerThread, asyncThread,
                "E14-2: 仍在调用线程中执行，检查 @EnableAsync 与 @Async 是否都加上");
        assertTrue(asyncThread != null && asyncThread.startsWith("task-"),
                "应由 Spring 默认线程池执行，实际线程名: " + asyncThread);
    }

    @Test
    void e14_3_send_sms_async_should_run_in_async_thread() throws Exception {
        String callerThread = Thread.currentThread().getName();
        String asyncThread = service.sendSmsAsync().get(5, TimeUnit.SECONDS);
        assertNotEquals(callerThread, asyncThread, "E14-3: sendSmsAsync 应在异步线程执行");
        assertTrue(asyncThread != null && asyncThread.startsWith("task-"), "实际线程名: " + asyncThread);
    }

    @Test
    void e14_4_this_call_should_stay_in_caller_thread() {
        service.create();
        assertEquals(Thread.currentThread().getName(), service.getSmsThread(),
                "this.sendSms() 不经过代理对象，@Async 不生效，仍在调用线程执行");
    }

    @Test
    void e14_4_send_sms_should_be_annotated_with_async() throws Exception {
        Method method = AsyncOrderService.class.getDeclaredMethod("sendSms");
        assertNotNull(method.getAnnotation(Async.class), "E14-4: private sendSms() 上需要 @Async 注解");
    }
}
