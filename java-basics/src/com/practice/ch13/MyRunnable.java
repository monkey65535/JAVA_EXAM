package com.practice.ch13;

/**
 * Java-13 线程入门 · 方式二：实现 Runnable（对应文档里的 MyRunnable）。
 *
 * TODO：实现 run()：
 *   · 计算 1 + 2 + ... + n 的和，存入 result；
 *   · 把 Thread.currentThread().getName() 记录到 runThreadName。
 * Runnable 本身不是线程，要交给 new Thread(runnable, "线程名") 才能启动。
 */
public class MyRunnable implements Runnable {
    private final int n;
    private int result;
    private String runThreadName;

    public MyRunnable(int n) {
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
