# 配置文件拆分（对应《Java进阶学习笔记》17. 配置文件拆分）

## 原文讲了什么

- 当配置项很多时，把 `application.yml` 拆成多个文件：`application-config.yml`（项目）、`application-datasource.yml`（数据库）、`application-oss.yml`（文件存储）、`application-security.yml`（安全）、`application-session.yml`（会话）等。
- 在主配置 `application.yml` 中用 `spring.config.import` 引入这些文件，它们才会被加载，写法：

```yaml
spring:
  config:
    import:
      - application-config.yml
      - application-datasource.yml
      - application-oss.yml
      - application-security.yml
      - application-session.yml
```

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E17-1 | 在 `application.yml` 中加入 `spring.config.import` 引入 5 个拆分文件 | `resources/application.yml` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch17-config-split     # 或：mvn -pl ch17-config-split test
```

初始状态：2 个测试中 1 个通过（检查拆分文件内容没有复制到主配置），1 个未通过。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. 注意 YAML 缩进：`spring` → `config` → `import` 是三层，`import` 下面是列表。
1. 拆分文件里已经是 `biz.*` 前缀的配置，不需要改动它们。
1. 如果启动时报 `ConfigDataResourceNotFoundException`，说明文件名写错了或路径不对；本模块里 5 个文件都在 `src/main/resources` 根目录。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch17-config-split` 的失败信息逐条排查。
