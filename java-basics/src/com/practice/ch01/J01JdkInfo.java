package com.practice.ch01;

/**
 * Java-1 · 观察运行环境（不算正式自测题，配合 labs/ch01-jdk-jre 实验一起看）
 * 直接运行本类的 main，观察：JVM 版本、运行时目录、类由谁加载、.class 文件在哪。
 */
public class J01JdkInfo {

    public static void main(String[] args) {
        System.out.println("java.version = " + System.getProperty("java.version"));
        System.out.println("java.home    = " + System.getProperty("java.home"));
        System.out.println("os.name      = " + System.getProperty("os.name"));
        System.out.println("本类全名     = " + J01JdkInfo.class.getName());
        System.out.println("本类简单名   = " + J01JdkInfo.class.getSimpleName() + ".class");
        System.out.println("本类所在包   = " + J01JdkInfo.class.getPackage().getName());
        System.out.println("加载器       = " + J01JdkInfo.class.getClassLoader());
        System.out.println();
        System.out.println("提示：.java 是源码；上面这个类的 .class 文件在 out/build 目录下，");
        System.out.println("      javac 负责把 .java 编译成 .class，java 负责运行 .class。");
    }
}
