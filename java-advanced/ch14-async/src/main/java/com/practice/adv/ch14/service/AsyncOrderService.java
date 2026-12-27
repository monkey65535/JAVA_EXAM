package com.practice.adv.ch14.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class AsyncOrderService {

    private final AtomicReference<String> smsThread = new AtomicReference<>();

    // TODO E14-2: 在方法上加 @Async，让它在 Spring 的线程池中异步执行
    public CompletableFuture<String> sendEmailAsync() {
        return CompletableFuture.completedFuture(currentThreadName());
    }

    // TODO E14-3: 在方法上加 @Async
    public CompletableFuture<String> sendSmsAsync() {
        return CompletableFuture.completedFuture(currentThreadName());
    }

    /**
     * TODO E14-4: 给 private 的 sendSms() 加上 @Async，
     * 并保持 create() 中通过 this.sendSms() 调用它（不要改成注入自己）。
     */
    private void sendSms() {
        smsThread.set(currentThreadName());
    }

    /** 下单：通过 this 调用同类中的异步方法 */
    public void create() {
        this.sendSms();
    }

    public String getSmsThread() {
        return smsThread.get();
    }

    private static String currentThreadName() {
        return Thread.currentThread().getName();
    }
}
