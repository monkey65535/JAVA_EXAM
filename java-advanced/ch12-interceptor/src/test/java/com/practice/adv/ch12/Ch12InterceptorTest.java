package com.practice.adv.ch12;

import com.practice.adv.ch12.trace.TraceRecorder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class Ch12InterceptorTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TraceRecorder recorder;

    @BeforeEach
    void clearRecorder() {
        recorder.clear();
    }

    @Test
    void e12_1_to_e12_4_annotated_endpoint_should_record_pre_post_complete() throws Exception {
        mockMvc.perform(get("/api/user/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("user:1"));
        assertEquals(List.of("pre:查询用户", "post", "complete"), recorder.events());
    }

    @Test
    void e12_4_excluded_path_should_not_be_intercepted() throws Exception {
        mockMvc.perform(get("/api/skip"))
                .andExpect(status().isOk())
                .andExpect(content().string("skip"));
        assertTrue(recorder.events().isEmpty(), "排除路径不应触发拦截器，实际: " + recorder.events());
    }

    @Test
    void e12_1_to_e12_3_exception_should_skip_post_but_keep_after_completion() throws Exception {
        assertThrows(Exception.class, () -> mockMvc.perform(get("/api/boom")));
        assertEquals(List.of("pre:no-annotation", "complete"), recorder.events(),
                "异常时 postHandle 不执行，但 afterCompletion 一定执行");
    }
}
