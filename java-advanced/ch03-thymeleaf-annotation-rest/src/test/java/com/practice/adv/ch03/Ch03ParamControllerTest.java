package com.practice.adv.ch03;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.charset.StandardCharsets;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class Ch03ParamControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void e03_5_1_request_param_and_url_query() throws Exception {
        mockMvc.perform(get("/test/hello1").param("arg", "1"))
                .andExpect(status().isOk())
                .andExpect(content().string("hello1:1"));
    }

    @Test
    void e03_5_2_path_variable() throws Exception {
        mockMvc.perform(get("/test/hello2/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("hello2:1"));
    }

    @Test
    void e03_5_3_request_body_json() throws Exception {
        mockMvc.perform(post("/test/hello3")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"tom\",\"age\":18}"))
                .andExpect(status().isOk())
                .andExpect(content().string("hello3:tom:18"));
    }

    @Test
    void e03_5_4_multipart_file() throws Exception {
        MockMultipartFile file = new MockMultipartFile("file", "hello.txt", "text/plain",
                "abc".getBytes(StandardCharsets.UTF_8));
        mockMvc.perform(multipart("/test/hello4").file(file))
                .andExpect(status().isOk())
                .andExpect(content().string("hello4:hello.txt:3"));
    }

    @Test
    void e03_5_5_write_response_directly() throws Exception {
        mockMvc.perform(post("/test/hello5"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.TEXT_PLAIN))
                .andExpect(content().string("hello5"));
    }

    @Test
    void e03_5_6_read_header_and_parameter_from_request() throws Exception {
        mockMvc.perform(get("/test/hello6").header("auth", "abc").param("name", "tom"))
                .andExpect(status().isOk())
                .andExpect(content().string("hello6:abc:tom"));
    }
}
