package com.practice.adv.ch18;

import com.practice.adv.ch18.config.ApiModeEnum;
import com.practice.adv.ch18.config.AppProperties;
import com.practice.adv.ch18.config.EnvEnum;
import com.practice.adv.ch18.config.SmsProperties;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class Ch18ConfigPropertiesTest {

    @Autowired
    private ApplicationContext ctx;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void e18_1_app_properties_should_bind_all_fields() {
        Map<String, AppProperties> beans = ctx.getBeansOfType(AppProperties.class);
        assertFalse(beans.isEmpty(), "E18-1: AppProperties 没有注册为 Bean，检查 @Configuration 与 @ConfigurationProperties");
        AppProperties p = beans.values().iterator().next();
        assertEquals("app-001", p.getId());
        assertEquals(ApiModeEnum.DEBUG, p.getMode());
        assertEquals(EnvEnum.DEV, p.getEnv());
        assertEquals("1.2.3", p.getVersion());
    }

    @Test
    void e18_1_relaxed_binding_should_map_kebab_case_to_camel_case() {
        Map<String, AppProperties> beans = ctx.getBeansOfType(AppProperties.class);
        assertFalse(beans.isEmpty(), "E18-1: AppProperties 没有注册为 Bean");
        AppProperties p = beans.values().iterator().next();
        assertEquals("ADMIN", p.getSuperAdminRole(), "super-admin-role 应绑定到 superAdminRole");
        assertEquals("/data/upload", p.getLocalFileDirectory(), "local-file-directory 应绑定到 localFileDirectory");
    }

    @Test
    void e18_2_sms_properties_should_bind() {
        Map<String, SmsProperties> beans = ctx.getBeansOfType(SmsProperties.class);
        assertFalse(beans.isEmpty(), "E18-2: SmsProperties 没有注册为 Bean，检查注释中的两个注解");
        SmsProperties p = beans.values().iterator().next();
        assertEquals("学习练习", p.getSignName());
        assertEquals("SMS_001", p.getTemplateCode());
    }

    @Test
    void e18_3_value_annotation_should_inject_app_id() throws Exception {
        mockMvc.perform(get("/config/value"))
                .andExpect(status().isOk())
                .andExpect(content().string("app-001"));
    }
}
