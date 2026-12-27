package com.practice.adv.ch22;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.practice.adv.ch22.dao.SystemDictDataMapper;
import com.practice.adv.ch22.dao.SystemDictMapper;
import com.practice.adv.ch22.entity.SystemDict;
import com.practice.adv.ch22.entity.SystemDictData;
import com.practice.adv.ch22.service.SystemDictService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class Ch22MybatisPlusTest {

    @Autowired
    private SystemDictMapper dictMapper;

    @Autowired
    private SystemDictDataMapper dataMapper;

    @Autowired
    private SystemDictService service;

    @Autowired
    private ApplicationContext ctx;

    @Test
    void e22_1_entity_annotations_should_be_present() throws Exception {
        TableName tableName = SystemDict.class.getAnnotation(TableName.class);
        assertNotNull(tableName, "E22-1: SystemDict 类上缺少 @TableName(\"system_dict\")");
        assertEquals("system_dict", tableName.value());

        TableId tableId = SystemDict.class.getDeclaredField("id").getAnnotation(TableId.class);
        assertNotNull(tableId, "E22-1: id 字段缺少 @TableId");
        assertEquals(IdType.AUTO, tableId.type(), "E22-1: 主键应使用数据库自增 IdType.AUTO");

        Field createdBy = SystemDict.class.getDeclaredField("createdBy");
        TableField createdField = createdBy.getAnnotation(TableField.class);
        assertNotNull(createdField, "E22-2: createdBy 缺少 @TableField(fill = FieldFill.INSERT)");
        assertEquals(FieldFill.INSERT, createdField.fill());
        assertEquals("created_by", createdField.value());

        TableField updatedField = SystemDict.class.getDeclaredField("updatedBy").getAnnotation(TableField.class);
        assertNotNull(updatedField, "E22-2: updatedBy 缺少 @TableField(fill = FieldFill.UPDATE)");
        assertEquals(FieldFill.UPDATE, updatedField.fill());
    }

    @Test
    void e22_2_meta_object_handler_bean_should_exist() {
        assertFalse(ctx.getBeansOfType(MetaObjectHandler.class).isEmpty(),
                "容器中应有 CommonMetaObjectHandler（@Component）");
    }

    @Test
    void e22_2_and_e22_4_create_should_insert_and_fill_insert_fields() {
        Integer id = service.create("测试字典", "test_dict", "ADMIN");
        assertNotNull(id, "E22-4: create 应返回新字典 id");
        SystemDict row = dictMapper.selectById(id);
        assertNotNull(row, "E22-4: insert 后应能按 id 查到记录");
        assertEquals("测试字典", row.getName());
        assertEquals("test_dict", row.getCode());
        assertEquals("ADMIN", row.getScopes());
        assertEquals(1, row.getCreatedBy(), "E22-2: createdBy 应被自动填充为 1");
        assertNotNull(row.getCreatedAt(), "E22-2: createdAt 应被自动填充");
    }

    @Test
    void e22_2_and_e22_4_rename_should_update_and_fill_update_fields() {
        assertTrue(service.rename(2, "性别2"), "E22-4: rename 应返回 true");
        SystemDict row = dictMapper.selectById(2);
        assertEquals("性别2", row.getName());
        assertEquals(1, row.getUpdatedBy(), "E22-2: updatedBy 应被自动填充为 1");
        assertNotNull(row.getUpdatedAt(), "E22-2: updatedAt 应被自动填充");
    }

    @Test
    void e22_4_list_by_scope_should_order_by_created_at_desc() {
        List<SystemDict> admin = service.listByScope("ADMIN");
        assertEquals(List.of("菜单类型", "管理员状态", "性别", "用户状态"),
                admin.stream().map(SystemDict::getName).toList(),
                "E22-4: 应只查到 scope=ADMIN 的字典并按 createdAt 倒序");
    }

    @Test
    void e22_3_and_e22_4_page_should_use_pagination_interceptor_and_like_condition() {
        Page<SystemDict> page = service.page("ADMIN", null, 1, 2);
        assertNotNull(page, "E22-4: page 返回了 null");
        assertEquals(4L, page.getTotal(), "E22-3: total 应为 4，检查是否注册了 MybatisPlusInterceptor + PaginationInnerInterceptor(DbType.H2)");
        assertEquals(2, page.getRecords().size(), "每页 2 条");
        assertEquals("菜单类型", page.getRecords().get(0).getName());
        assertEquals("管理员状态", page.getRecords().get(1).getName());

        Page<SystemDict> filtered = service.page("ADMIN", "状态", 1, 10);
        assertNotNull(filtered, "E22-4: 带 name 条件的 page 返回了 null");
        assertEquals(2L, filtered.getTotal(), "ADMIN 下名称包含“状态”的应有 2 条（用户状态、管理员状态）");
    }

    @Test
    void e22_4_exists_by_code_should_work() {
        assertTrue(service.existsByCode("gender"), "E22-4: gender 应存在");
        assertFalse(service.existsByCode("not_exists"), "E22-4: not_exists 不应存在");
    }

    @Test
    void e22_4_delete_by_id_should_work() {
        assertEquals(1, dictMapper.deleteById(6), "BaseMapper.deleteById 应删除 1 行");
        assertNull(dictMapper.selectById(6), "删除后应查不到该记录");
    }

    @Test
    void e22_5_custom_select_with_annotation_should_return_dict_data() {
        try {
            List<SystemDictData> rows = dataMapper.selectByDictId(1);
            assertEquals(2, rows.size(), "E22-5: dict_id=1 应有 2 条字典数据");
            assertEquals("正常", rows.get(0).getLabel());
            assertEquals("1", rows.get(0).getDataValue());
            assertEquals("停用", rows.get(1).getLabel());
        } catch (Exception e) {
            fail("E22-5: 自定义查询失败（检查 @Select 是否加到接口方法上）: " + e.getMessage());
        }
    }
}
