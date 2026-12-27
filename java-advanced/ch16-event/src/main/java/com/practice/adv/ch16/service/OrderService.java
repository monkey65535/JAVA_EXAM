package com.practice.adv.ch16.service;

import com.practice.adv.ch16.event.OrderSmsEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    // TODO E16-6: 用 @Resource 注入 ApplicationEventPublisher
    private ApplicationEventPublisher applicationEventPublisher;

    @Transactional
    public void create(Integer orderId, boolean fail) {
        System.out.println("订单创建完成");
        System.out.println("准备事件发布");
        // TODO E16-6: 发布事件：applicationEventPublisher.publishEvent(new OrderSmsEvent(orderId));
        System.out.println("事件发布完成");
        if (fail) {
            throw new RuntimeException("模拟业务异常，事务回滚");
        }
    }
}
