package com.practice.adv.ch07;

import com.practice.adv.ch07.core.model.ApiResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Ch07ApiResponseTest {

    @Test
    void e07_1_success_with_code_message_data() {
        ApiResponse<String> resp = ApiResponse.success(201, "已创建", "data-1");
        assertNotNull(resp, "E07-1: success(code, message, data) 返回了 null");
        assertEquals(201, resp.getCode());
        assertEquals("已创建", resp.getMessage());
        assertEquals("data-1", resp.getData());
    }

    @Test
    void e07_2_success_with_data() {
        ApiResponse<String> resp = ApiResponse.success("data-2");
        assertNotNull(resp, "E07-2: success(data) 返回了 null");
        assertEquals(200, resp.getCode());
        assertEquals("成功", resp.getMessage());
        assertEquals("data-2", resp.getData());
    }

    @Test
    void e07_3_success_without_args() {
        ApiResponse<Object> resp = ApiResponse.success();
        assertNotNull(resp, "E07-3: success() 返回了 null");
        assertEquals(200, resp.getCode());
        assertEquals("成功", resp.getMessage());
        assertNull(resp.getData());
    }

    @Test
    void e07_4_failed_with_code_and_message() {
        ApiResponse<Object> resp = ApiResponse.failed(400, "参数错误");
        assertNotNull(resp, "E07-4: failed(code, message) 返回了 null");
        assertEquals(400, resp.getCode());
        assertEquals("参数错误", resp.getMessage());
        assertNull(resp.getData());
    }

    @Test
    void e07_5_failed_with_message() {
        ApiResponse<Object> resp = ApiResponse.failed("业务失败");
        assertNotNull(resp, "E07-5: failed(message) 返回了 null");
        assertEquals(500, resp.getCode());
        assertEquals("业务失败", resp.getMessage());
        assertNull(resp.getData());
    }

    @Test
    void e07_6_failed_without_args() {
        ApiResponse<Object> resp = ApiResponse.failed();
        assertNotNull(resp, "E07-6: failed() 返回了 null");
        assertEquals(500, resp.getCode());
        assertEquals("系统错误", resp.getMessage());
        assertNull(resp.getData());
    }

    @Test
    void e07_7_setters_and_generic_type_work() {
        ApiResponse<List<String>> resp = new ApiResponse<>();
        resp.setCode(200);
        resp.setMessage("ok");
        resp.setData(Arrays.asList("a", "b"));
        assertEquals(Arrays.asList("a", "b"), resp.getData());
    }

    @Test
    void e07_8_schema_annotations_are_present() throws Exception {
        Schema classSchema = ApiResponse.class.getAnnotation(Schema.class);
        assertNotNull(classSchema, "类上应有 @Schema 注解");
        assertEquals("ApiResponse", classSchema.name());
        for (String name : new String[]{"code", "message", "data"}) {
            Field f = ApiResponse.class.getDeclaredField(name);
            assertNotNull(f.getAnnotation(Schema.class), "字段 " + name + " 上应有 @Schema 注解");
        }
    }
}
