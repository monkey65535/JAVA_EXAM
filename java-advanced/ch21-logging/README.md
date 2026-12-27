# 日志处理（对应《Java进阶学习笔记》21. 日志处理）

## 原文讲了什么

- logback 概念：`property`（变量）、`appender`（输出器，控制台 / 滚动文件）、`root`（根 logger）；日志级别从低到高 `TRACE < DEBUG < INFO < WARN < ERROR`。
- Spring Boot 集成 logback 只需在 resources 下放 `logback-spring.xml`（支持 `<springProperty>` 从 Spring 配置读取值）。
- 文档配置：`<springProperty name="logbackLevel" source="logging.root.level"/>`、`logbackAppender` 同理；`development` 控制台 appender，pattern `%d %p (%file:%line\) - %m%n`，charset UTF-8；`production` 滚动文件 appender（`SizeAndTimeBasedRollingPolicy`，`log/webapp-%d{yyyy-MM-dd}.%i.log`，`maxHistory 30`，`maxFileSize 20MB`）；`root level="${logbackLevel}"` 引用 `${logbackAppender}`。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E21-1 | 用 `<springProperty scope="context">` 读取 `logging.root.level` 与 `logging.appender` | `resources/logback-spring.xml` |
| E21-2 | 配置 `development` 控制台 appender（ConsoleAppender + encoder pattern + UTF-8） | `resources/logback-spring.xml` |
| E21-3 | 配置 `production` 滚动文件 appender（RollingFileAppender + SizeAndTimeBasedRollingPolicy + File + encoder） | `resources/logback-spring.xml` |
| E21-4 | 配置 `<root level="${logbackLevel}">` 和 `<appender-ref ref="${logbackAppender}"/>` | `resources/logback-spring.xml` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch21-logging     # 或：mvn -pl ch21-logging test
```

初始状态：2 个测试全部未通过（运行期 root 仍是 DEBUG 且没有挂载 development；XML 结构断言也失败）。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. starter 的 `logback-spring.xml` 里只有注释，注释里已经写出每一段必须的标签、类名、文件名、阈值。
1. 注意文件名必须是 `logback-spring.xml`（不是 `logback.xml`），`<springProperty>` 才会生效。
1. 测试既做运行期检查（root 级别 INFO、唯一挂载 development 且是 ConsoleAppender），也做静态 XML 结构检查（production 的滚动策略、maxHistory、maxFileSize、pattern 等）。
1. pattern 里文档写的是 `(%file:%line\) - %m%n`，括号需要用反斜杠转义，测试按文档原样比对。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch21-logging` 的失败信息逐条排查。
