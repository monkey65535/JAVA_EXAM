package com.practice.ch14;

import com.practice.common.Check;
import java.lang.reflect.Modifier;

/**
 * J14 · Java-14 并发及解决方案
 * 先把同包的 BalanceAccount.java 按 TODO 补全，再运行本类。
 * 说明：
 *   · computeSynchronized 的判分是确定的（反射检查方法上是否有 synchronized 修饰符 + 并发跑完余额为 0）；
 *   · computeWithLock 的判分靠并发压力测试（各 100000 次 +1 / -1 后余额应为 0）；
 *   · 最后会用未加锁的 computeUnsafe 跑一次演示，输出可能不是 0（不参与判分，只用来观察现象）。
 */
public class J14Concurrency {

    private static void compute(BalanceAccount account, String mode, int value) {
        if ("unsafe".equals(mode)) {
            account.computeUnsafe(value);
        } else if ("sync".equals(mode)) {
            account.computeSynchronized(value);
        } else {
            account.computeWithLock(value);
        }
    }

    /** 启动两个线程：一个循环 rounds 次 +1，另一个循环 rounds 次 -1，等待它们都结束 */
    private static void runTwoThreads(final BalanceAccount account, final String mode, final int rounds)
            throws InterruptedException {
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < rounds; i++) {
                    compute(account, mode, 1);
                }
            }
        });
        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < rounds; i++) {
                    compute(account, mode, -1);
                }
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }

    public static void main(String[] args) throws Exception {
        Check.begin("J14 并发及解决方案：synchronized / ReentrantLock");

        try {
            int modifiers = BalanceAccount.class.getMethod("computeSynchronized", int.class).getModifiers();
            Check.isTrue("computeSynchronized 方法带 synchronized 修饰符",
                    Modifier.isSynchronized(modifiers));
        } catch (NoSuchMethodException e) {
            Check.isTrue("找到 computeSynchronized(int) 方法", false);
        }

        final int rounds = 100000;

        BalanceAccount syncAccount = new BalanceAccount();
        runTwoThreads(syncAccount, "sync", rounds);
        Check.eq("synchronized 版本：" + rounds + " 次 +1 与 -1 后 balance 为 0",
                syncAccount.getBalance(), 0);

        BalanceAccount lockAccount = new BalanceAccount();
        runTwoThreads(lockAccount, "lock", rounds);
        Check.eq("ReentrantLock 版本：" + rounds + " 次 +1 与 -1 后 balance 为 0",
                lockAccount.getBalance(), 0);

        // 文档同款现象演示（只打印，不判分）：不加锁时结果可能不是 0
        BalanceAccount unsafeAccount = new BalanceAccount();
        runTwoThreads(unsafeAccount, "unsafe", 20000);
        System.out.println("  [DEMO] 未加锁：20000 次 +1 与 -1 后 balance = " + unsafeAccount.getBalance()
                + "（理想应为 0；多跑几次会看到不同结果）");

        Check.end();
    }
}
