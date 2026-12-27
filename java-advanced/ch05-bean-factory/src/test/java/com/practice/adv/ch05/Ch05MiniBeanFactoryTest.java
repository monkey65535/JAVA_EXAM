package com.practice.adv.ch05;

import com.practice.adv.ch05.mini.MiniBeanFactory;
import com.practice.adv.ch05.mini.TestController;
import com.practice.adv.ch05.mini.TestService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Ch05MiniBeanFactoryTest {

    private MiniBeanFactory factory;

    @BeforeEach
    void setUp() {
        factory = new MiniBeanFactory();
        factory.registerBean("testService", TestService.class);
        factory.registerBean("testController", TestController.class);
    }

    @Test
    void e05_1_get_bean_should_return_instance() throws Exception {
        Object bean = factory.getBean("testService");
        assertNotNull(bean, "E05-1: getBean 返回了 null，先完成 registerBean 与实例创建");
        assertTrue(bean instanceof TestService, "E05-1: 返回的应是 TestService 实例");
    }

    @Test
    void e05_2_get_bean_should_cache_singleton() throws Exception {
        Object first = factory.getBean("testService");
        Object second = factory.getBean("testService");
        assertNotNull(first, "E05-2: getBean 返回了 null");
        assertSame(first, second, "E05-2: 第二次 getBean 应直接从实例池返回同一个对象");
    }

    @Test
    void e05_3_annotated_fields_should_be_injected() throws Exception {
        Object bean = factory.getBean("testController");
        assertNotNull(bean, "E05-3: 还没有创建出 testController 实例");
        TestController controller = (TestController) bean;
        assertNotNull(controller.getTestService(), "E05-3: @Autowired 字段没有被注入");
        assertSame(factory.getBean("testService"), controller.getTestService(),
                "E05-3: 注入的应是同一个 testService 实例");
        assertEquals("controller:mini-service", controller.hello());
    }

    @Test
    void e05_4_unknown_bean_should_throw_runtime_exception() {
        RuntimeException ex = assertThrows(RuntimeException.class, () -> factory.getBean("notExists"));
        assertNotNull(ex.getMessage(), "异常应带说明信息");
        assertTrue(ex.getMessage().contains("未定义"),
                "E05-4: 异常信息应包含 Bean 未定义，实际为: " + ex.getMessage());
    }
}
