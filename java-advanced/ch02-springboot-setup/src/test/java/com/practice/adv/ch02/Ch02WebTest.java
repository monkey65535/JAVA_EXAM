package com.practice.adv.ch02;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class Ch02WebTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void e02_3_hello_endpoint_should_return_hello() {
        ResponseEntity<String> resp = restTemplate.getForEntity(
                "http://localhost:" + port + "/test/hello", String.class);
        assertEquals(HttpStatus.OK, resp.getStatusCode(), "GET /test/hello 应返回 200");
        assertEquals("hello", resp.getBody(), "GET /test/hello 应返回 hello");
    }
}
