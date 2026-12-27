# 搭建 SpringBoot（对应《Java进阶学习笔记》2. 搭建SpringBoot）

## 原文讲了什么

- 用 IDEA 新建 Maven 基础项目（maven-archetype-quickstart），选择 JDK 17+，得到一个空壳 Maven 工程。
- 在 `pom.xml` 引入 `spring-boot-starter-parent`（文档版本 3.5.16）与 `spring-boot-starter-web`，并配置 `spring-boot-maven-plugin`。
- 在 `src/main/resources` 下新建 `application.yml` 配置 `server.port`。
- 启动类：`@SpringBootApplication` + `SpringApplication.run(Application.class, args)`。
- Controller：`@RestController` + `@RequestMapping("/test")` + `@GetMapping("/hello")`，访问 `localhost:8080/test/hello` 返回 hello。
- 本模块的 `pom.xml` 与启动类 `main` 方法已经按文档准备好；你补的是启动类注解、配置、Controller 注解与方法体。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E02-1 | 启动类 `Application` 加 `@SpringBootApplication` | `ch02/Application.java` |
| E02-2 | `TestController` 加 `@RestController` 与 `@RequestMapping("/test")` | `ch02/TestController.java` |
| E02-3 | `hello()` 加 `@GetMapping("/hello")` 并返回 `"hello"` | `ch02/TestController.java` |
| E02-4 | `application.yml` 配置 `server.port: 8080` | `resources/application.yml` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch02-springboot-setup     # 或：mvn -pl ch02-springboot-setup test
```

初始状态：4 个测试全部未通过（Web 启动测试报 error，因为启动类还没标注 `@SpringBootApplication`）。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. `@SpringBootApplication` 自带 `@Configuration` + `@EnableAutoConfiguration` + `@ComponentScan`，所以 Controller 会被自动扫描。
1. `pom.xml` 不需要写版本号，parent 的 dependencyManagement 已统一管理。
1. E02-3 的 Web 测试会真实启动内嵌 Tomcat（随机端口），第一次启动需要几秒。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch02-springboot-setup` 的失败信息逐条排查。
