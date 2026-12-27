package com.practice.adv.ch03;

import com.practice.adv.ch03.annotation.ApiMethod;
import com.practice.adv.ch03.annotation.DemoApi;
import org.junit.jupiter.api.Test;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

class Ch03AnnotationTest {

    @Test
    void e03_1_api_method_should_be_runtime_method_annotation() {
        Target target = ApiMethod.class.getAnnotation(Target.class);
        assertNotNull(target, "E03-1: @ApiMethod 缺少 @Target");
        assertArrayEquals(new ElementType[]{ElementType.METHOD}, target.value(),
                "E03-1: @Target 应为 ElementType.METHOD");
        Retention retention = ApiMethod.class.getAnnotation(Retention.class);
        assertNotNull(retention, "E03-1: @ApiMethod 缺少 @Retention");
        assertEquals(RetentionPolicy.RUNTIME, retention.value(),
                "E03-1: 需要运行时读取注解，@Retention 应为 RUNTIME");
        assertNotNull(ApiMethod.class.getAnnotation(Documented.class),
                "E03-1: @ApiMethod 缺少 @Documented");
    }

    @Test
    void e03_1_api_method_values_can_be_read_by_reflection() throws Exception {
        Method method = DemoApi.class.getMethod("findUser", int.class);
        ApiMethod annotation = method.getAnnotation(ApiMethod.class);
        assertNotNull(annotation, "反射读不到 @ApiMethod，检查 @Retention 是否为 RUNTIME");
        assertEquals("查询用户", annotation.name());
        assertEquals("按 ID 查询用户", annotation.description());
    }
}
