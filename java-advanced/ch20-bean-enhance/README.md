# Spring Bean 增强（对应《Java进阶学习笔记》20. Spring Bean增强）

## 原文讲了什么

- 增强：普通对象做不到，但 Spring Bean 可以做到。四类增强：依赖注入增强、代理增强（AOP）、功能增强（`@Transactional`、`@Async`、`@EventListener`、`@Validated` 等）、作用域 / 生命周期增强。
- 作用域：默认单例；`@Scope(BeanDefinition.SCOPE_PROTOTYPE)` 多例；request / session / application（文档附 `proxyMode = ScopedProxyMode.TARGET_CLASS` 说明）。
- 生命周期增强：`BeanPostProcessor`（初始化前后）、`Aware` 系列（如 `ApplicationContextAware` 拿到容器）、`@PostConstruct`（初始化后）。
- 文档示例 `TestService implements ApplicationContextAware` 与 `@PostConstruct public void init()`。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E20-1 | 给 `PrototypeBean` 加 `@Component` 与 `@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)` | `bean/PrototypeBean.java` |
| E20-2 | `ContextAwareService.setApplicationContext` 保存 `applicationContext` | `bean/ContextAwareService.java` |
| E20-3 | 给 `LifecycleBean.init` 加 `@PostConstruct`，把 `initialized` 设为 true | `bean/LifecycleBean.java` |
| E20-4 | `TraceBeanPostProcessor` 两个方法：对 `TraceTarget` 记录 `before:beanName` / `after:beanName`，返回原 bean | `processor/TraceBeanPostProcessor.java` |
| E20-5 | `ValueBean.version` 用 `@Value("${app.version}")` 注入 | `bean/ValueBean.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch20-bean-enhance     # 或：mvn -pl ch20-bean-enhance test
```

初始状态：6 个测试中 1 个通过（默认单例对照），5 个未通过。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. 多例需要同时加 `@Component`（成为 Bean）和 `@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)`；只加 `@Component` 仍是单例，`assertNotSame` 会失败。
1. `BeanPostProcessor` 会在每个 Bean 的 `@PostConstruct` 前后被调用，所以用 `bean instanceof TraceTarget` 过滤，最终 Tracker 里依次是 `before:traceTarget`、`init`、`after:traceTarget`。
1. `@PostConstruct` 的 import 是 `jakarta.annotation.PostConstruct`（Spring Boot 3 用 jakarta 命名空间）。
1. `@Value` 的 import 是 `org.springframework.beans.factory.annotation.Value`。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch20-bean-enhance` 的失败信息逐条排查。
