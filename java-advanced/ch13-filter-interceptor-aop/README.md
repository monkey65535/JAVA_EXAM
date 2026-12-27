# 过滤器 & 拦截器 & AOP 对比（对应《Java进阶学习笔记》13. 过滤器&拦截器&AOP对比）

## 原文讲了什么

- 三者位置（文档图）：`N 个过滤器` 在 DispatcherServlet 之外最外层；`拦截器` 在 DispatcherServlet 的 `doDispatch` 里、Controller 前后；`AOP` 切的是 Spring Bean 的方法（图中切 service）。
- 过滤器适合：提前响应、减少 controller 调用（未登录、验签失败、IP 不在白名单、请求频繁直接打回）。
- 拦截器适合：能拿到接口方法信息（如注解）——权限拦截、基于注解的登录验证、操作日志、接口用时监控、接口上下文（租户 ID）。
- AOP 适合：只要是 Spring Bean 的方法都可以切——统一异常处理、权限、统一日志、缓存注解、事务、数据权限。
- 执行顺序图：`preHandle` → `@Before` → `@Around` → `@After`/`@AfterReturning`/`@AfterThrowing` → `postHandle/afterCompletion`。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E13-1 | `OrderFilter.doFilter`：放行前记录 `filter-before`，放行后记录 `filter-after` | `filter/OrderFilter.java` |
| E13-2 | `OrderInterceptor`：`preHandle` 记录 `interceptor-pre`；`postHandle` 记录 `interceptor-post`；`afterCompletion` 记录 `interceptor-complete` | `interceptor/OrderInterceptor.java` |
| E13-3 | `OrderWebConfig` 注册拦截器，拦截 `/**`，`order(1)` | `config/OrderWebConfig.java` |
| E13-4 | `OrderAspect` 切 `OrderService` 的 `@Before` / `@After`，记录 `aspect-before` / `aspect-after` | `aspect/OrderAspect.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch13-filter-interceptor-aop     # 或：mvn -pl ch13-filter-interceptor-aop test
```

初始状态：1 个综合测试未通过（初始只记录了 `controller`、`service`）。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. 把 4 处补全后，请求 `/order/flow` 的完整执行序列应为 9 步：`filter-before → interceptor-pre → controller → aspect-before → service → aspect-after → interceptor-post → interceptor-complete → filter-after`。
1. 注意 `controller` 比 `aspect-before` 先出现：Controller 方法体先执行，调用到 Service 时才进入 AOP 切面。
1. 如果 AOP 没生效，检查 `OrderAspect` 是否同时有 `@Aspect` 与 `@Component`（starter 已有），以及切点表达式包名是否正确。
1. 这一题是复习题：相当于把 ch11、ch12、ch10 各写一遍，但放到同一条请求链路上理解先后顺序。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch13-filter-interceptor-aop` 的失败信息逐条排查。
