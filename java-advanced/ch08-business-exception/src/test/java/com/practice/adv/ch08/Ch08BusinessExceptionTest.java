package com.practice.adv.ch08;

import com.practice.adv.ch08.core.exception.BusinessException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Ch08BusinessExceptionTest {

    @Test
    void e08_1_should_store_code_and_message() {
        BusinessException ex = new BusinessException(40001, "余额不足");
        assertEquals(40001, ex.getCode(), "E08-1: code 没有被保存");
        assertEquals("余额不足", ex.getMessage(), "E08-1: message 应通过 super(message) 传给父类");
    }

    @Test
    void e08_2_should_be_a_runtime_exception() {
        BusinessException ex = new BusinessException(500, "系统繁忙");
        assertTrue(ex instanceof RuntimeException, "业务异常应继承 RuntimeException");
        RuntimeException caught = assertThrows(RuntimeException.class, () -> {
            throw ex;
        });
        assertSame(ex, caught);
    }

    @Test
    void e08_3_code_can_be_changed_by_setter() {
        BusinessException ex = new BusinessException(1, "msg");
        ex.setCode(2);
        assertEquals(2, ex.getCode());
    }
}
