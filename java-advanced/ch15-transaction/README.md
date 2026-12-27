# 事务（对应《Java进阶学习笔记》15. 事务）

## 原文讲了什么

- 文档：「事务就是多个增删改操作需要同时完成，任意一个失败都认为整个业务失败。添加 `@Transactional` 注解即可」。
- 文档示例 `create`：先插入字典行，再插入默认字典数据行；中间抛 `RuntimeException` 时会整体回滚。
- 注意：事务是数据库行为，不是 Spring 的行为；Spring 只是通过代理帮你开启事务、提交/回滚事务。默认只对 `RuntimeException`（及 Error）回滚。
- 本地环境说明：本机没装 MySQL，本模块改用 H2 内存库 + `JdbcTemplate`（真实数据库、真实事务管理器），逻辑与文档完全一致。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E15-1 | 给 `DictService.create` 加上 `@Transactional`，让 failAt=1 / 2 时已执行的插入全部回滚 | `service/DictService.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch15-transaction     # 或：mvn -pl ch15-transaction test
```

初始状态：4 个测试中 1 个通过（正常提交路径无需事务也能过），3 个未通过。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. 加 `import org.springframework.transaction.annotation.Transactional;` 与 `@Transactional` 到方法上。
1. 默认回滚规则是 RuntimeException，文档里抛的就是 `RuntimeException`，无需额外配置。
1. `failAt=1` 只插了 `system_dict`；`failAt=2` 两张表都插了；修复后两种情况 `select count(*)` 都应为 0。
1. starter 里 `schema.sql` 的列名用的是 `data_value`（因为 `value` 在某些数据库是保留字）。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch15-transaction` 的失败信息逐条排查。
