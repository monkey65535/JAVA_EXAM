package com.practice.adv.ch06;

import com.practice.adv.ch06.config.Knife4jConfig;
import com.practice.adv.ch06.service.Banner;
import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class Ch06Knife4jBeanTest {

    @Autowired
    private ApplicationContext ctx;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void e06_2_openapi_bean_should_carry_document_info() {
        Map<String, OpenAPI> beans = ctx.getBeansOfType(OpenAPI.class);
        assertFalse(beans.isEmpty(), "E06-2: 容器里没有 OpenAPI Bean，检查 @Bean 是否加上");
        OpenAPI api = beans.values().iterator().next();
        assertNotNull(api.getInfo(), "OpenAPI 应设置 info");
        assertEquals("Study项目接口文档", api.getInfo().getTitle());
        assertEquals("1.0.0", api.getInfo().getVersion());
        assertEquals("提供...系统接口", api.getInfo().getDescription());
    }

    @Test
    void e06_1_configuration_class_creates_singleton_bean() {
        Map<String, Knife4jConfig> beans = ctx.getBeansOfType(Knife4jConfig.class);
        assertFalse(beans.isEmpty(), "E06-1: Knife4jConfig 不是容器里的 Bean，检查 @Configuration");
        Knife4jConfig config = beans.values().iterator().next();
        assertSame(config.customOpenAPI(), config.customOpenAPI(),
                "@Configuration 默认会代理 @Bean 方法，多次调用返回同一个单例");
    }

    @Test
    void e06_2_api_docs_endpoint_should_show_configured_info() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.info.title").value("Study项目接口文档"))
                .andExpect(jsonPath("$.info.version").value("1.0.0"));
    }

    @Test
    void e06_3_bean_method_parameter_should_be_injected() {
        Map<String, Banner> beans = ctx.getBeansOfType(Banner.class);
        assertFalse(beans.isEmpty(), "E06-3: 容器里没有 Banner，检查 @Bean 是否加上");
        assertEquals("banner:greeting", beans.values().iterator().next().text(),
                "E06-3: @Bean 方法的 GreetingService 参数应由容器注入");
    }
}
