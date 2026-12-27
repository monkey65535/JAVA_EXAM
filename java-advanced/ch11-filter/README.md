# 过滤器（对应《Java进阶学习笔记》11. 过滤器）

## 原文讲了什么

- 过滤器（`jakarta.servlet.Filter`）位于 Servlet 容器层，在请求进入 DispatcherServlet 之前 / 离开之后执行；适合做登录验证、防重复提交、黑名单、请求频率拦截。
- 文档 `AuthFilter`：`@Order(1)` + `@Component`（`@WebFilter` 在 Spring Boot 中不生效，需要 `@ServletComponentScan` 或改用 `@Component`）；取请求头 `x-user-token`，为空时用 `ApiResponse.response` 写出 `failed(401, "未登录")` 并 `return` 不往下走，否则 `filterChain.doFilter` 放行。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E11-1 | 在 `AuthFilter.doFilter` 读取 `x-user-token`：为空写回 `ApiResponse.failed(401, "未登录")` 并 return；否则放行 | `filter/AuthFilter.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch11-filter     # 或：mvn -pl ch11-filter test
```

初始状态：2 个测试中 1 个通过（带 token 放行），1 个未通过（缺 token 拦截）。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. 用 `((HttpServletRequest) servletRequest).getHeader("x-user-token")`，注意 doFilter 的参数类型是 ServletRequest/Response，要强转。
1. 写成 `ApiResponse.response(response, ApiResponse.failed(401, "未登录")); return;`，**不要**再调用 `filterChain.doFilter`。
1. 看 `CallCounter` 断言：被拦截的请求不能到达 Controller（计数仍为 0）。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch11-filter` 的失败信息逐条排查。
