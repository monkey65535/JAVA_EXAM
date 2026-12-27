package com.practice.adv.ch11;

import com.practice.adv.ch11.trace.CallCounter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class Ch11FilterTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CallCounter counter;

    @BeforeEach
    void resetCounter() {
        counter.reset();
    }

    @Test
    void e11_1_request_without_token_should_be_rejected_with_401_json() throws Exception {
        mockMvc.perform(get("/api/hello"))
                .andExpect(status().isOk())
                .andExpect(header().string("content-type", containsString("application/json")))
                .andExpect(jsonPath("$.code").value(401))
                .andExpect(jsonPath("$.message").value("未登录"));
        assertEquals(0, counter.get(), "没有 token 的请求不应到达 Controller");
    }

    @Test
    void e11_1_request_with_token_should_pass() throws Exception {
        mockMvc.perform(get("/api/hello").header("x-user-token", "abc"))
                .andExpect(status().isOk())
                .andExpect(content().string("hello"));
        assertEquals(1, counter.get(), "带 token 的请求应该到达 Controller");
    }
}
