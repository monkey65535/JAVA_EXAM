package com.practice.adv.ch04;

import com.practice.adv.ch04.service.OrderService;
import com.practice.adv.ch04.service.TestService;
import com.practice.adv.ch04.web.ConstructorController;
import com.practice.adv.ch04.web.FieldController;
import com.practice.adv.ch04.web.SetterController;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.web.servlet.MockMvc;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class Ch04InjectionTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ApplicationContext ctx;

    @Test
    void e04_1_field_injection_with_resource() throws Exception {
        mockMvc.perform(get("/field")).andExpect(status().isOk()).andExpect(content().string("service-hello"));

        Field field = FieldController.class.getDeclaredField("testService");
        assertNotNull(field.getAnnotation(Resource.class), "E04-1: 字段上需要加 @Resource");
        field.setAccessible(true);
        assertSame(ctx.getBean(TestService.class), field.get(ctx.getBean(FieldController.class)),
                "注入的应该是容器里的同一个 TestService 单例");
    }

    @Test
    void e04_2_setter_injection() throws Exception {
        mockMvc.perform(get("/setter")).andExpect(status().isOk()).andExpect(content().string("service-hello"));

        Method setter = SetterController.class.getMethod("setTestService", TestService.class);
        boolean annotated = setter.isAnnotationPresent(Autowired.class) || setter.isAnnotationPresent(Resource.class);
        assertTrue(annotated, "E04-2: setter 方法上需要 @Autowired 或 @Resource");
    }

    @Test
    void e04_3_constructor_injection() throws Exception {
        mockMvc.perform(get("/constructor")).andExpect(status().isOk()).andExpect(content().string("service-hello"));

        Constructor<?>[] constructors = ConstructorController.class.getDeclaredConstructors();
        assertEquals(1, constructors.length, "应只保留一个构造方法");
        assertEquals(1, constructors[0].getParameterCount(), "E04-3: 构造方法需要一个 TestService 参数");
        assertEquals(TestService.class, constructors[0].getParameterTypes()[0]);
    }

    @Test
    void e04_4_bean_factory_method_parameter_injection() {
        OrderService orderService = ctx.getBeansOfType(OrderService.class).values().stream().findFirst().orElse(null);
        assertNotNull(orderService, "E04-4: 容器里没有 OrderService，检查 @Bean 是否加上");
        assertEquals("order-by-service-hello", orderService.placeOrder(),
                "E04-4: @Bean 方法的 TestService 参数应由容器自动注入");
    }

    @Test
    void e04_5_injected_service_is_singleton_and_new_object_has_no_dependency() {
        TestService a = ctx.getBean(TestService.class);
        TestService b = ctx.getBean(TestService.class);
        assertSame(a, b, "默认作用域下 Spring Bean 是单例");
        assertEquals("null", new FieldController().field(), "自己 new 出来的对象不会享受依赖注入");
    }
}
