package com.practice.adv.ch16.listener;

import com.practice.adv.ch16.event.OrderSmsEvent;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class OrderEventListener {

    private final List<String> plainEvents = new CopyOnWriteArrayList<>();
    private final List<String> txEvents = new CopyOnWriteArrayList<>();

    // TODO E16-1: 加上 @EventListener 注解；方法体内：
    //             plainEvents.add("plain:" + event.getOrderId());
    public void handleOrderSmsEvent(OrderSmsEvent event) {
    }

    // TODO E16-2: 加上 @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    //             方法体内：txEvents.add("before-commit:" + event.getOrderId());
    public void beforeCommit(OrderSmsEvent event) {
    }

    // TODO E16-3: 加上 @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    //             方法体内：txEvents.add("after-commit:" + event.getOrderId());
    public void afterCommit(OrderSmsEvent event) {
    }

    // TODO E16-4: 加上 @TransactionalEventListener(phase = TransactionPhase.AFTER_ROLLBACK)
    //             方法体内：txEvents.add("after-rollback:" + event.getOrderId());
    public void afterRollback(OrderSmsEvent event) {
    }

    // TODO E16-5: 加上 @TransactionalEventListener(phase = TransactionPhase.AFTER_COMPLETION)
    //             方法体内：txEvents.add("after-completion:" + event.getOrderId());
    public void afterCompletion(OrderSmsEvent event) {
    }

    public List<String> plainEvents() {
        return List.copyOf(plainEvents);
    }

    public List<String> txEvents() {
        return List.copyOf(txEvents);
    }

    public void clear() {
        plainEvents.clear();
        txEvents.clear();
    }
}
