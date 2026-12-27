package com.practice.adv.ch21;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.Appender;
import ch.qos.logback.core.ConsoleAppender;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class Ch21LoggingTest {

    @Test
    void e21_1_to_e21_4_root_logger_should_use_config_values() {
        LoggerContext context = (LoggerContext) LoggerFactory.getILoggerFactory();
        Logger root = context.getLogger(Logger.ROOT_LOGGER_NAME);

        assertEquals(Level.INFO, root.getLevel(),
                "E21-1/E21-4: root 级别应为 INFO（来自 application.yml 的 logging.root.level=info）");

        List<String> appenderNames = new ArrayList<>();
        Iterator<Appender<ILoggingEvent>> it = root.iteratorForAppenders();
        while (it.hasNext()) {
            Appender<ILoggingEvent> appender = it.next();
            appenderNames.add(appender.getName());
            assertTrue(appender instanceof ConsoleAppender,
                    "E21-4: root 应挂载 ${logbackAppender}=development 对应的控制台输出器");
        }
        assertEquals(List.of("development"), appenderNames,
                "E21-4: root 应只挂载 development 输出器，实际: " + appenderNames);
    }

    @Test
    void e21_1_to_e21_4_logback_xml_should_define_required_structure() throws Exception {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("logback-spring.xml")) {
            assertNotNull(in, "classpath 下找不到 logback-spring.xml");
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            Document doc = factory.newDocumentBuilder().parse(in);

            // 1) springProperty
            Map<String, String> propSources = new HashMap<>();
            NodeList props = doc.getElementsByTagName("springProperty");
            for (int i = 0; i < props.getLength(); i++) {
                Element e = (Element) props.item(i);
                propSources.put(e.getAttribute("name"), e.getAttribute("source"));
            }
            assertEquals("logging.root.level", propSources.get("logbackLevel"),
                    "E21-1: 缺少 <springProperty name=\"logbackLevel\" source=\"logging.root.level\"/>");
            assertEquals("logging.appender", propSources.get("logbackAppender"),
                    "E21-1: 缺少 <springProperty name=\"logbackAppender\" source=\"logging.appender\"/>");

            // 2) appenders
            Element development = null;
            Element production = null;
            NodeList appenders = doc.getElementsByTagName("appender");
            for (int i = 0; i < appenders.getLength(); i++) {
                Element e = (Element) appenders.item(i);
                if ("development".equals(e.getAttribute("name"))) {
                    development = e;
                } else if ("production".equals(e.getAttribute("name"))) {
                    production = e;
                }
            }
            assertNotNull(development, "E21-2: 缺少 name=development 的 appender");
            assertTrue(development.getAttribute("class").endsWith("ConsoleAppender"),
                    "E21-2: development 应是 ConsoleAppender");
            Element devEncoder = firstChild(development, "encoder");
            assertNotNull(devEncoder, "E21-2: development 缺少 encoder");
            assertEquals("%d %p (%file:%line\\)- %m%n", childText(devEncoder, "pattern"),
                    "E21-2: 控制台日志 pattern 与要求不一致");
            assertEquals("UTF-8", childText(devEncoder, "charset"), "E21-2: charset 应为 UTF-8");

            assertNotNull(production, "E21-3: 缺少 name=production 的 appender");
            assertTrue(production.getAttribute("class").endsWith("RollingFileAppender"),
                    "E21-3: production 应是 RollingFileAppender");
            assertEquals("log/webapp.log", childText(production, "File"), "E21-3: File 应为 log/webapp.log");

            Element policy = firstChild(production, "rollingPolicy");
            assertNotNull(policy, "E21-3: production 缺少 rollingPolicy");
            assertTrue(policy.getAttribute("class").endsWith("SizeAndTimeBasedRollingPolicy"),
                    "E21-3: rollingPolicy 应是 SizeAndTimeBasedRollingPolicy");
            assertEquals("log/webapp-%d{yyyy-MM-dd}.%i.log", childText(policy, "fileNamePattern"),
                    "E21-3: fileNamePattern 与要求不一致");
            assertEquals("30", childText(policy, "maxHistory"), "E21-3: maxHistory 应为 30");
            assertEquals("20MB", childText(policy, "maxFileSize"), "E21-3: maxFileSize 应为 20MB");

            // 3) root
            NodeList roots = doc.getElementsByTagName("root");
            assertEquals(1, roots.getLength(), "E21-4: 应有且仅有一个 root");
            Element root = (Element) roots.item(0);
            assertEquals("${logbackLevel}", root.getAttribute("level"),
                    "E21-4: root 的 level 应引用 ${logbackLevel}");
            Element ref = firstChild(root, "appender-ref");
            assertNotNull(ref, "E21-4: root 缺少 appender-ref");
            assertEquals("${logbackAppender}", ref.getAttribute("ref"),
                    "E21-4: appender-ref 的 ref 应引用 ${logbackAppender}");
        } catch (Exception e) {
            fail("解析 logback-spring.xml 失败: " + e.getMessage());
        }
    }

    private static Element firstChild(Element parent, String tag) {
        for (Node n = parent.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n instanceof Element && tag.equals(((Element) n).getTagName())) {
                return (Element) n;
            }
        }
        return null;
    }

    private static String childText(Element parent, String tag) {
        Element e = firstChild(parent, tag);
        return e == null ? null : e.getTextContent().trim();
    }
}
