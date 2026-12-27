# 集成 MyBatis Plus（对应《Java进阶学习笔记》22. 集成MyBatis Plus）

## 原文讲了什么

- 依赖：`mybatis-plus-spring-boot3-starter`、`mybatis-plus-jsqlparser`（分页拦截器迁移到这里）、`pagehelper-spring-boot-starter`、`druid-spring-boot-3-starter`、`mysql-connector-j`（文档版本 3.5.14 / 3.5.14 / 2.1.1 / 1.2.27 / 9.3.0）。
- 配置：`spring.datasource`、`mybatis-plus.mapper-locations`、`map-underscore-to-camel-case: true`；启动类 `@MapperScan("com.study.dao")`。
- `BaseMapper<T>` 常用方法：`insert`、`deleteById`、`deleteByIds`、`updateById`、`update(entity, wrapper)`、`selectById`、`selectByIds`、`selectList(wrapper)`、`selectPage(page, wrapper)`、`selectCount(wrapper)`、`exists(wrapper)`。
- `QueryWrapper` 链式：`like(condition, column, value)`、`eq`、`orderByDesc`；`Page<>(pageNo, pageSize)` 分页；需要注册 `MybatisPlusInterceptor` + `PaginationInnerInterceptor`。
- 通用字段处理：实体上 `@TableField(value = "created_by", fill = FieldFill.INSERT)` 等标记；`CommonMetaObjectHandler implements MetaObjectHandler` 里 `strictInsertFill` / `strictUpdateFill` 自动填充 `createdBy/createdAt/updatedBy/updatedAt`。
- Mapper.xml 非必须，简单 SQL 可用 `@Select` 注解直接写在 Mapper 接口上。
- 本地环境说明：本机未装 MySQL，本模块用 H2 的 MySQL 兼容模式 + `schema.sql` / `data.sql` 启动真实 MyBatis Plus；配置真实 MySQL 时把 `spring.datasource` 换成 `jdbc:mysql://...`、`PaginationInnerInterceptor(DbType.MYSQL)`。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E22-1 | `SystemDict` 加 `@TableName("system_dict")`、`id` 加 `@TableId(value = "id", type = IdType.AUTO)` | `entity/SystemDict.java` |
| E22-2 | `SystemDict` 的 `createdBy/createdAt/updatedBy/updatedAt/deleted` 加 `@TableField`（前四个带 `fill`，`deleted` 映射列名）；在 `CommonMetaObjectHandler` 实现 `insertFill` / `updateFill` | `entity/SystemDict.java`、`handler/CommonMetaObjectHandler.java` |
| E22-3 | `MybatisPlusConfig` 用 `@Bean` 注册 `MybatisPlusInterceptor` 并 `addInnerInterceptor(new PaginationInnerInterceptor(DbType.H2))` | `config/MybatisPlusConfig.java` |
| E22-4 | `SystemDictService` 实现 `create`、`listByScope`、`page`（like 条件 + eq + orderByDesc）、`existsByCode`、`rename` | `service/SystemDictService.java` |
| E22-5 | `SystemDictDataMapper.selectByDictId` 加 `@Select("select * from system_dict_data where dict_id = #{dictId} order by sort_no")` | `dao/SystemDictDataMapper.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch22-mybatis-plus     # 或：mvn -pl ch22-mybatis-plus test
```

初始状态：9 个测试中 2 个通过（MetaObjectHandler Bean 存在、deleteById），7 个未通过。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. `@TableField` 的 `fill` 用 `FieldFill.INSERT` / `FieldFill.UPDATE`；`@TableField("deleted")` 用来把驼峰映射到列。
1. `CommonMetaObjectHandler`：`this.strictInsertFill(metaObject, "createdBy", Integer.class, 1);` 与 `LocalDateTime.class, LocalDateTime.now()`；`updateFill` 对应 `strictUpdateFill`。
1. 分页必须注册 `MybatisPlusInterceptor` Bean，否则 `selectPage` 不会生成 `limit`，`total` 为 0。
1. `QueryWrapper` 的 lambda 写法：`wrapper.lambda().like(condition, SystemDict::getName, name).eq(SystemDict::getScopes, scope).orderByDesc(SystemDict::getCreatedAt)`。
1. `rename` 先 `selectById`，改 `name` 后 `updateById`，观察 `updatedBy`、`updatedAt` 被自动填充。
1. H2 里 `ALTER TABLE system_dict ALTER COLUMN id RESTART WITH 100` 让新增数据从 id=100 开始，避免和种子数据主键冲突；测试类有 `@Transactional`，每个测试结束自动回滚。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch22-mybatis-plus` 的失败信息逐条排查。
