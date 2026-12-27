package com.practice.adv.ch02;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class Ch02SetupTest {

    @Test
    void e02_1_application_should_be_annotated_as_spring_boot_app() {
        assertTrue(Application.class.isAnnotationPresent(SpringBootApplication.class),
                "E02-1: 给 Application 加上 @SpringBootApplication 注解");
    }

    @Test
    @SuppressWarnings("unchecked")
    void e02_4_application_yml_should_set_server_port_8080() {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("application.yml")) {
            assertNotNull(in, "classpath 下找不到 application.yml");
            Map<String, Object> root = new Yaml().load(in);
            assertNotNull(root, "application.yml 内容为空");
            Object server = root.get("server");
            assertTrue(server instanceof Map, "E02-4: application.yml 里缺少 server 配置");
            assertEquals(8080, ((Map<String, Object>) server).get("port"),
                    "E02-4: server.port 应配置为 8080");
        } catch (Exception e) {
            fail("读取 application.yml 失败: " + e.getMessage());
        }
    }

    @Test
    void e02_2_and_e02_3_controller_should_be_annotated_and_return_hello() throws Exception {
        Class<?> c = TestController.class;
        assertTrue(c.isAnnotationPresent(RestController.class),
                "E02-2: TestController 缺少 @RestController");
        RequestMapping rm = c.getAnnotation(RequestMapping.class);
        assertNotNull(rm, "E02-2: TestController 缺少 @RequestMapping(\"/test\")");
        assertTrue(Arrays.asList(rm.value()).contains("/test"),
                "E02-2: @RequestMapping 的值应为 /test");

        Method hello = c.getMethod("hello");
        GetMapping gm = hello.getAnnotation(GetMapping.class);
        assertNotNull(gm, "E02-3: hello() 缺少 @GetMapping(\"/hello\")");
        assertTrue(Arrays.asList(gm.value()).contains("/hello"));
        assertEquals("hello", new TestController().hello(),
                "E02-3: hello() 应返回字符串 \"hello\"");
    }
}
