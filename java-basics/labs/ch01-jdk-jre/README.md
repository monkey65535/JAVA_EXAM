# 实验 01：JDK vs JRE、.java 与 .class（对应 Java-1）

文档原文要点：
- **JDK**（Java Development Kit）：可以**编译** `.java`，也能**运行** `.class`。
- **JRE**（Java Runtime Environment）：**只能运行** `.class`，不能编译 `.java`。
- `.java` 是源码文件（类似 `.vue`），`.class` 是 JDK 编译后的产物，可以被 JDK 或 JRE 运行。
- 开发只需要安装 JDK；文档推荐 **JDK 17**（本机现有 JDK 1.8 也能做这个实验）。

## 实验步骤（在 Git Bash 里做；cmd 把 `/` 换成 `\` 即可）

```bash
cd java-practice/java-basics/labs/ch01-jdk-jre

# 1. 查看版本，确认你用的是 JDK 还是 JRE
javac -version
java -version

# 2. 编译：.java -> .class（先建个 out 目录放产物，避免污染源码目录）
mkdir -p out
javac -d out Hello.java
ls out            # 应该看到 Hello.class
file out/Hello.class   # 没有 file 命令的话跳过这行

# 3. 运行：注意运行的是类名 Hello（不带 .class 后缀），用 -cp 指定 class 所在目录
java -cp out Hello

# 4. 验证“运行只需要 .class，不需要 .java”：
#    把 Hello.java 临时改名，再运行一次，应该仍然输出 Hello, Java!
mv Hello.java Hello.java.bak
java -cp out Hello
mv Hello.java.bak Hello.java

# 5. 观察包与 .class 的关系（进阶）：加了 package 后 .class 会落到包目录里
#    （J03 会正式练，这里先跳过即可）
```

## 自检问题（先写在纸上/注释里，再找我核对）

1. 如果把 `javac` 删掉、只保留 `java`，还能完成第 2 步吗？这对应 JDK 和 JRE 的什么区别？
2. 第 4 步把 `Hello.java` 改名后仍能运行，说明运行依赖的是 `.java` 还是 `.class`？
3. `.class` 里装的是什么？为什么换一台机器只要有 JRE 就能运行同一个 `.class`？
4. 文档推荐安装哪个版本的 JDK？`java -version` 显示 1.8 说明你当前装的是哪个版本？

## 额外观察

运行 `src/com/practice/ch01/J01JdkInfo.java` 的 `main`（IDEA 里直接右键运行，或命令行 `java src/com/practice/ch01/J01JdkInfo.java`，JDK 11+ 支持直接运行单文件源码），把输出里的 `java.version` 和 `java.home` 记下来：`java.home` 指向的就是 JRE/JDK 的运行时目录。
