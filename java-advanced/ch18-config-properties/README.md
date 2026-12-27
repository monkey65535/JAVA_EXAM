# 配置类（对应《Java进阶学习笔记》18. 配置类）

## 原文讲了什么

- 配置值可以在 Bean 中用 `${配置名}` 读取，但文档建议用配置类统一读取：`@Configuration` + `@ConfigurationProperties(prefix = "app", ignoreInvalidFields = true)`。
- 文档 `AppProperties` 字段：`id`、`mode`（`ApiModeEnum`）、`env`（`EnvEnum`）、`version`、`superAdminRole`（对应 `super-admin-role`）、`localFileDirectory`（对应 `local-file-directory`）。
- 文档还提到按业务继续拆：短信可以拆出 `application-sms.yml` + `SmsProperties.java`。
- `@ConfigurationProperties` 支持松散绑定：YAML 的 kebab-case 会绑定到 Java 的 camelCase。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E18-1 | 给 `AppProperties` 加 `@Configuration` 与 `@ConfigurationProperties(prefix = "app", ignoreInvalidFields = true)` | `config/AppProperties.java` |
| E18-2 | 给 `SmsProperties` 加 `@Configuration` 与 `@ConfigurationProperties(prefix = "sms")` | `config/SmsProperties.java` |
| E18-3 | `ConfigValueController.appId` 用 `@Value("${app.id}")` 注入 | `web/ConfigValueController.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch18-config-properties     # 或：mvn -pl ch18-config-properties test
```

初始状态：4 个测试全部未通过。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. 两个注解的 import：`org.springframework.context.annotation.Configuration` 与 `org.springframework.boot.context.properties.ConfigurationProperties`。
1. `mode` / `env` 是枚举，YAML 里写 `DEBUG` / `DEV` 会按枚举名自动转换。
1. `@Value` 的 import 是 `org.springframework.beans.factory.annotation.Value`；不写注解时字段为 null，接口返回字符串 `"null"`。
1. 测试里用 `ctx.getBeansOfType(AppProperties.class)` 是因为类还没注册成 Bean 时 `getBean` 会直接抛异常，不好定位。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch18-config-properties` 的失败信息逐条排查。
