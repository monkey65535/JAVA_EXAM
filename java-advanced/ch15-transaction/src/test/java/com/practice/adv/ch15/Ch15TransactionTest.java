package com.practice.adv.ch15;

import com.practice.adv.ch15.service.DictService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class Ch15TransactionTest {

    @Autowired
    private DictService dictService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @BeforeEach
    void cleanTables() {
        jdbcTemplate.update("delete from system_dict_data");
        jdbcTemplate.update("delete from system_dict");
    }

    private int count(String table) {
        Integer n = jdbcTemplate.queryForObject("select count(*) from " + table, Integer.class);
        return n == null ? 0 : n;
    }

    @Test
    void e15_1_normal_create_commits_both_inserts() {
        Integer id = dictService.create("性别", 0);
        assertNotNull(id, "正常创建应返回字典 id");
        assertEquals(1, count("system_dict"));
        assertEquals(1, count("system_dict_data"));
        Integer dictId = jdbcTemplate.queryForObject("select dict_id from system_dict_data", Integer.class);
        assertEquals(id, dictId);
    }

    @Test
    void e15_1_fail_after_first_insert_should_rollback() {
        assertThrows(RuntimeException.class, () -> dictService.create("失败一", 1));
        assertEquals(0, count("system_dict"), "E15-1: 第一次插入应回滚，检查 @Transactional 是否加上");
        assertEquals(0, count("system_dict_data"));
    }

    @Test
    void e15_1_fail_after_second_insert_should_rollback() {
        assertThrows(RuntimeException.class, () -> dictService.create("失败二", 2));
        assertEquals(0, count("system_dict"), "E15-1: 两次插入都应回滚");
        assertEquals(0, count("system_dict_data"), "E15-1: 两次插入都应回滚");
    }

    @Test
    void e15_1_create_should_be_annotated_with_transactional() throws Exception {
        Method method = DictService.class.getMethod("create", String.class, int.class);
        assertNotNull(method.getAnnotation(Transactional.class),
                "E15-1: DictService.create 上需要 @Transactional 注解");
    }
}
