package com.practice.adv.ch03;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class Ch03RestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void e03_4_get_mapping() throws Exception {
        mockMvc.perform(get("/test2/hello")).andExpect(status().isOk()).andExpect(content().string("获取"));
    }

    @Test
    void e03_4_post_mapping() throws Exception {
        mockMvc.perform(post("/test2/hello")).andExpect(status().isOk()).andExpect(content().string("新增"));
    }

    @Test
    void e03_4_put_mapping() throws Exception {
        mockMvc.perform(put("/test2/hello")).andExpect(status().isOk()).andExpect(content().string("全量替换"));
    }

    @Test
    void e03_4_patch_mapping() throws Exception {
        mockMvc.perform(patch("/test2/hello")).andExpect(status().isOk()).andExpect(content().string("局部替换"));
    }

    @Test
    void e03_4_delete_mapping() throws Exception {
        mockMvc.perform(delete("/test2/hello")).andExpect(status().isOk()).andExpect(content().string("删除"));
    }
}
