# IoC 容器与 Bean 工厂（对应《Java进阶学习笔记》5. IoC容器与Bean工厂）

## 原文讲了什么

- 几者关系：IoC 是思想/结果；DI 是实现 IoC 的手段/目标；Bean 工厂是 DI 的具体实现逻辑；IoC 容器（如 `ApplicationContext`）管理整套 Bean。
- 文档给出一个 `BeanFactory` 雏形：用 `ConcurrentHashMap` 保存实例池 `INSTANCES` 与类信息 `BEANS`；`getBean` 先查实例池（单例），再反射创建实例，再遍历字段对 `@Autowired` / `@Resource` 递归 `getBean` 注入，最后放入实例池。
- 理解 Spring 容器 `ApplicationContext` 如何管理单例 Bean 即可。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E05-1 | 实现 `registerBean` 与 `getBean` 的「查实例池 → 反射创建 → 放入实例池」 | `mini/MiniBeanFactory.java` |
| E05-2 | 第二次 `getBean` 直接返回同一个实例（单例） | `mini/MiniBeanFactory.java` |
| E05-3 | 遍历字段，对带 `@Autowired` 或 `@Resource` 的字段递归注入 | `mini/MiniBeanFactory.java` |
| E05-4 | Bean 不存在时抛出 `RuntimeException`，消息包含 `Bean xxx 未定义` | `mini/MiniBeanFactory.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch05-bean-factory     # 或：mvn -pl ch05-bean-factory test
```

初始状态：5 个测试中 1 个通过（真实 Spring 容器的对照测试），4 个未通过。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. `getBean` 声明 `throws Exception` 是方法签名已写好的，内部反射异常直接往外抛即可。
1. 注入前一定要 `field.setAccessible(true)`，因为字段是私有的。
1. 递归 `getBean(field.getName())` 要求注册名（如 `testService`）与字段名一致——文档的实现就是按字段名查找。
1. `INSTANCES` 和 `BEANS` 两个 Map 的名字已经给了，不要绕过它们自己再建。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch05-bean-factory` 的失败信息逐条排查。
