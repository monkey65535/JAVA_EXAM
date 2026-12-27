package com.practice.adv.ch17;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class Ch17ConfigSplitTest {

    @Autowired
    private Environment env;

    @Test
    void e17_1_values_from_all_five_split_files_should_be_loaded() {
        assertEquals("study-adv", env.getProperty("biz.config.name"), "application-config.yml 未生效");
        assertEquals("1.0.0", env.getProperty("biz.config.version"), "application-config.yml 未生效");
        assertEquals("jdbc:h2:mem:ch17", env.getProperty("biz.datasource.url"), "application-datasource.yml 未生效");
        assertEquals("sa", env.getProperty("biz.datasource.username"), "application-datasource.yml 未生效");
        assertEquals("https://oss.example.com", env.getProperty("biz.oss.endpoint"), "application-oss.yml 未生效");
        assertEquals("study-bucket", env.getProperty("biz.oss.bucket"), "application-oss.yml 未生效");
        assertEquals("7200", env.getProperty("biz.security.token-expire"), "application-security.yml 未生效");
        assertEquals("1800", env.getProperty("biz.session.timeout"), "application-session.yml 未生效");
    }

    @Test
    void e17_1_main_application_yml_should_import_instead_of_duplicating_config() {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("application.yml")) {
            assertNotNull(in, "找不到 application.yml");
            String content = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            assertTrue(content.contains("application-config.yml"), "E17-1: application.yml 中应通过 spring.config.import 引入 application-config.yml");
            assertTrue(content.contains("application-datasource.yml"), "E17-1: 应引入 application-datasource.yml");
            assertTrue(content.contains("application-oss.yml"), "E17-1: 应引入 application-oss.yml");
            assertTrue(content.contains("application-security.yml"), "E17-1: 应引入 application-security.yml");
            assertTrue(content.contains("application-session.yml"), "E17-1: 应引入 application-session.yml");
            assertFalse(content.contains("oss.example.com"), "具体配置值应留在 application-oss.yml，不要复制到主配置");
            assertFalse(content.contains("jdbc:h2:mem:ch17"), "数据源配置应留在 application-datasource.yml");
        } catch (Exception e) {
            fail("读取 application.yml 失败: " + e.getMessage());
        }
    }
}
