package com.practice.ch13;

/**
 * Java-13 线程入门 · 方式一：继承 Thread（对应文档里的 MyThread）。
 *
 * TODO：实现 run()：
 *   · 计算 1 + 2 + ... + n 的和，存入 result；
 *   · 把 Thread.currentThread().getName() 记录到 runThreadName。
 * 注意：启动线程要调用 start()（由 J13Thread 负责）；直接调用 run() 只是普通方法调用。
 */
public class MyThread extends Thread {
    private final int n;
    private int result;
    private String runThreadName;

    public MyThread(String name, int n) {
        super(name);
        this.n = n;
    }

    @Override
    public void run() {
        // TODO
    }

    public int getResult() {
        return result;
    }

    public String getRunThreadName() {
        return runThreadName;
    }
}
