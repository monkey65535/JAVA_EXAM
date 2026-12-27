# CGLIB 动态代理（对应《Java进阶学习笔记》19. CGLIB动态代理）

## 原文讲了什么

- 代理：A 调 C，中间加一层 B；动态指代理对象/代理类是在运行时生成的。
- CGLIB 代理逻辑（文档 1~4 步）：① 确认被代理对象 C；② 动态生成代理类 B **继承** C，重写 C 的方法；③ 在重写方法里通过反射 `method.invoke(obj, args)` 调回 C 的原方法；④ 用代理对象调用方法，就完成代理。
- JDK 动态代理：要求目标类实现接口，`Proxy.newProxyInstance(loader, interfaces, handler)`。
- 代理失效场景：① 不通过代理对象调用（`this.method()` 自调用）；② `private` 方法无法被继承/重写；③ `final` 方法可继承但不可重写；④ `static` 方法挂在类上不经过对象。`@Async`、`@Transactional` 失效都是这个原因。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E19-1 | 实现 `CglibProxyFactory.create`：`Enhancer` 设置 `superclass` 与 `callback`，调用 `create()` | `proxy/CglibProxyFactory.java` |
| E19-2 | 实现 `JdkProxyFactory.create`：`Proxy.newProxyInstance(...)` | `proxy/JdkProxyFactory.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch19-cglib-proxy     # 或：mvn -pl ch19-cglib-proxy test
```

初始状态：4 个测试中 1 个通过（自调用不经过代理的演示测试），3 个未通过。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. 本项目没有额外引入 cglib，直接使用 Spring 重新打包在 `spring-core` 里的 API：`org.springframework.cglib.proxy.Enhancer` / `MethodInterceptor`。
1. `Enhancer` 用法固定三步：`setSuperclass(superClass)`、`setCallback(interceptor)`、`enhancer.create()`。
1. JDK 代理：`Proxy.newProxyInstance(interfaceType.getClassLoader(), new Class<?>[]{interfaceType}, handler)`。
1. 测试还验证了：Proxy 只能代理接口，传入普通类 `UserService.class` 会被 JDK 自己抛出 `IllegalArgumentException`。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch19-cglib-proxy` 的失败信息逐条排查。
