package com.practice.adv.ch20;

import com.practice.adv.ch20.bean.ContextAwareService;
import com.practice.adv.ch20.bean.LifecycleBean;
import com.practice.adv.ch20.bean.PrototypeBean;
import com.practice.adv.ch20.bean.SingletonBean;
import com.practice.adv.ch20.bean.ValueBean;
import com.practice.adv.ch20.trace.TraceRecorder;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class Ch20BeanEnhanceTest {

    @Autowired
    private ApplicationContext ctx;

    @Autowired
    private TraceRecorder recorder;

    @Test
    void e20_1_prototype_scope_should_create_new_instance_each_time() {
        Map<String, PrototypeBean> beans = ctx.getBeansOfType(PrototypeBean.class);
        assertFalse(beans.isEmpty(), "E20-1: 容器中没有 PrototypeBean，检查 @Component 与 @Scope");
        PrototypeBean first = ctx.getBean(PrototypeBean.class);
        PrototypeBean second = ctx.getBean(PrototypeBean.class);
        assertNotSame(first, second, "E20-1: prototype 作用域每次获取都应是新实例");
    }

    @Test
    void e20_1_singleton_is_same_instance_by_default() {
        SingletonBean a = ctx.getBean(SingletonBean.class);
        SingletonBean b = ctx.getBean(SingletonBean.class);
        assertSame(a, b, "默认 singleton 作用域多次获取是同一个实例");
    }

    @Test
    void e20_2_aware_interface_should_receive_application_context() {
        Map<String, ContextAwareService> beans = ctx.getBeansOfType(ContextAwareService.class);
        assertFalse(beans.isEmpty(), "容器中没有 ContextAwareService");
        ContextAwareService service = beans.values().iterator().next();
        assertNotNull(service.getApplicationContext(), "E20-2: ApplicationContext 没有被注入");
        assertSame(ctx, service.getApplicationContext(), "Aware 回调传入的应是同一个容器对象");
    }

    @Test
    void e20_3_post_construct_should_run_after_creation() {
        LifecycleBean bean = ctx.getBean(LifecycleBean.class);
        assertTrue(bean.isInitialized(), "E20-3: @PostConstruct 方法没有执行，初始化标记仍为 false");
    }

    @Test
    void e20_4_bean_post_processor_should_wrap_init() {
        List<String> events = recorder.events();
        assertEquals(List.of("before:traceTarget", "init", "after:traceTarget"), events,
                "E20-4: BeanPostProcessor 应在 @PostConstruct 前后被调用，实际: " + events);
    }

    @Test
    void e20_5_value_annotation_should_inject_config() {
        ValueBean bean = ctx.getBean(ValueBean.class);
        assertEquals("9.9.9", bean.getVersion(), "E20-5: @Value(\"${app.version}\") 没有注入成功");
    }
}
