package com.practice.adv.ch09;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class Ch09GlobalExceptionTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void e09_0_normal_response_works() throws Exception {
        mockMvc.perform(get("/api/ok"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("成功"))
                .andExpect(jsonPath("$.data").value("数据"));
    }

    @Test
    void e09_1_and_e09_2_business_exception_should_be_handled() throws Exception {
        mockMvc.perform(get("/api/biz"))
                .andExpect(status().isOk())
                .andExpect(header().string("content-type", containsString("application/json")))
                .andExpect(jsonPath("$.code").value(40001))
                .andExpect(jsonPath("$.message").value("余额不足"))
                .andExpect(jsonPath("$.data").doesNotExist());
    }

    @Test
    void e09_3_unknown_exception_should_return_generic_failure() throws Exception {
        mockMvc.perform(get("/api/unknown"))
                .andExpect(status().isOk())
                .andExpect(header().string("content-type", containsString("application/json")))
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").value("未知错误"));
    }

    @Test
    void e09_4_api_docs_should_still_work_with_global_handler() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("openapi")));
    }
}
