package com.practice.adv.ch16;

import com.practice.adv.ch16.event.OrderSmsEvent;
import com.practice.adv.ch16.listener.OrderEventListener;
import com.practice.adv.ch16.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationEventPublisher;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class Ch16EventTest {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderEventListener listener;

    @Autowired
    private ApplicationEventPublisher publisher;

    @BeforeEach
    void clearListener() {
        listener.clear();
    }

    @Test
    void e16_1_to_e16_5_commit_should_fire_plain_and_transactional_listeners() {
        orderService.create(100, false);
        assertEquals(List.of("plain:100"), listener.plainEvents(),
                "E16-1: @EventListener 方法应立即收到事件");
        List<String> txEvents = listener.txEvents();
        assertEquals(3, txEvents.size(), "E16-2~E16-5: 提交时应触发 before-commit、after-commit、after-completion 三个监听器，实际: " + txEvents);
        assertEquals("before-commit:100", txEvents.get(0), "BEFORE_COMMIT 监听器应最先执行，实际: " + txEvents);
        assertTrue(txEvents.contains("after-commit:100"), "缺少 after-commit，实际: " + txEvents);
        assertTrue(txEvents.contains("after-completion:100"), "缺少 after-completion，实际: " + txEvents);
    }

    @Test
    void e16_4_rollback_should_fire_after_rollback_and_after_completion_only() {
        assertThrows(RuntimeException.class, () -> orderService.create(200, true));
        assertEquals(List.of("plain:200"), listener.plainEvents());
        List<String> txEvents = listener.txEvents();
        assertEquals(2, txEvents.size(), "E16-4: 回滚时应只触发 after-rollback 与 after-completion，实际: " + txEvents);
        assertTrue(txEvents.contains("after-rollback:200"), "缺少 after-rollback，实际: " + txEvents);
        assertTrue(txEvents.contains("after-completion:200"), "缺少 after-completion，实际: " + txEvents);
        assertFalse(txEvents.contains("before-commit:200"), "回滚不应触发 before-commit");
        assertFalse(txEvents.contains("after-commit:200"), "回滚不应触发 after-commit");
    }

    @Test
    void e16_7_transactional_listener_should_not_fire_without_transaction() {
        publisher.publishEvent(new OrderSmsEvent(300));
        assertEquals(List.of("plain:300"), listener.plainEvents());
        assertTrue(listener.txEvents().isEmpty(),
                "没有事务时 @TransactionalEventListener 不会执行（除非设置 fallbackExecution = true）");
    }
}
