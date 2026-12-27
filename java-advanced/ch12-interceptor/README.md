# 拦截器（对应《Java进阶学习笔记》12. 拦截器）

## 原文讲了什么

- `HandlerInterceptor` 三个方法：`preHandle`（Controller 前，返回 true 放行；可拿到 `HandlerMethod` 上的注解）、`postHandle`（Controller 返回后，**有异常不执行**）、`afterCompletion`（请求完成，**有无异常都执行**）。
- 通过 `WebMvcConfigurer#addInterceptors` 注册：`addPathPatterns`、`excludePathPatterns`、`order`。
- 文档 `TraceInterceptor`：从 `HandlerMethod` 读 `@ApiMethod` 注解；`TraceInterceptorConfig` 注册拦截路径、排除路径、顺序。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E12-1 | `preHandle`：`handler` 强转 `HandlerMethod`，读 `@ApiMethod`，记录 `pre:注解名` 或 `pre:no-annotation`，返回 true | `interceptor/TraceInterceptor.java` |
| E12-2 | `postHandle` 记录 `post` | `interceptor/TraceInterceptor.java` |
| E12-3 | `afterCompletion` 记录 `complete` | `interceptor/TraceInterceptor.java` |
| E12-4 | 在 `TraceInterceptorConfig.addInterceptors` 注册：`/**`、排除 `/api/skip`、`order(1)` | `config/TraceInterceptorConfig.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch12-interceptor     # 或：mvn -pl ch12-interceptor test
```

初始状态：3 个测试中 1 个通过（排除路径测试因为尚未注册拦截器），2 个未通过。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. 读方法注解：`((HandlerMethod) handler).getMethodAnnotation(ApiMethod.class)`，可能为 null。
1. `/api/boom` 抛异常时 `postHandle` 不会执行，但 `afterCompletion` 会执行，期望事件为 `pre:no-annotation`、`complete`。
1. 注册写法：`registry.addInterceptor(traceInterceptor).addPathPatterns("/**").excludePathPatterns("/api/skip").order(1);`
1. 注意 `/api/skip` 没有被拦截，所以 recorder 为空。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch12-interceptor` 的失败信息逐条排查。
