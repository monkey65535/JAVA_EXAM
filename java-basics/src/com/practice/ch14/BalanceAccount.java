package com.practice.ch14;

import java.util.concurrent.locks.ReentrantLock;

/**
 * Java-14 并发及解决方案（复现文档里的 balance 示例）。
 * 文档示例：t1 线程循环 1000 次 compute(1)，t2 线程循环 1000 次 compute(-1)，
 * 理想情况最终 balance 应为 0；如果不加保护，balance = balance + value 的
 * “1.读取balance 2.计算 3.赋值balance”三步会被交错执行，最终结果经常不是 0。
 * 文档给出的两种解决方案：
 *   ① public static synchronized void compute(int value)
 *   ② private static final ReentrantLock LOCK = new ReentrantLock();
 *      LOCK.lock(); ... LOCK.unlock();
 */
public class BalanceAccount {
    private int balance = 0;

    // 文档同款锁对象
    private final ReentrantLock lock = new ReentrantLock();

    public int getBalance() {
        return balance;
    }

    public void reset() {
        balance = 0;
    }

    /** 文档里的原始写法（不安全，仅用于观察并发问题）：balance = balance + value; */
    public void computeUnsafe(int value) {
        balance = balance + value;
    }

    /**
     * TODO 1：用 synchronized 修饰这个方法，保证“读取-计算-赋值”不会被别的线程打断。
     * 提示：在方法签名前加 synchronized 关键字，方法体保持 balance = balance + value;
     */
    public void computeSynchronized(int value) {
        balance = balance + value;
    }

    /**
     * TODO 2：用 lock 对象保护 balance = balance + value;
     * 提示：lock.lock(); try { balance = balance + value; } finally { lock.unlock(); }
     * （一定要把 unlock 放在 finally 里，避免抛异常后永远不释放锁）
     */
    public void computeWithLock(int value) {
        balance = balance + value;
    }
}
