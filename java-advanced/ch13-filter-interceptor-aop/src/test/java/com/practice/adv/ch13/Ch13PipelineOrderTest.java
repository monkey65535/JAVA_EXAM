package com.practice.adv.ch13;

import com.practice.adv.ch13.trace.OrderRecorder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class Ch13PipelineOrderTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private OrderRecorder recorder;

    @BeforeEach
    void clearRecorder() {
        recorder.clear();
    }

    @Test
    void e13_filter_interceptor_and_aop_should_run_in_expected_order() throws Exception {
        mockMvc.perform(get("/order/flow"))
                .andExpect(status().isOk())
                .andExpect(content().string("ok"));

        List<String> expected = List.of(
                "filter-before",        // 过滤器：最外层，进入 Servlet 容器前
                "interceptor-pre",      // 拦截器：DispatcherServlet 内，Controller 之前
                "controller",           // Controller 方法体开始，随后调用 Service
                "aspect-before",        // AOP：切 Service 方法（调用 Service 时进入切面）
                "service",              // Service 方法体
                "aspect-after",         // AOP：Service 方法返回后
                "interceptor-post",     // 拦截器：Controller 返回后
                "interceptor-complete", // 拦截器：整个请求完成
                "filter-after"          // 过滤器：放行回来后
        );
        assertEquals(expected, recorder.steps());
    }
}
