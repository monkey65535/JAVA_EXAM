package com.practice.ch13;

import com.practice.common.Check;

/**
 * J13 · Java-13 线程入门：MyThread（继承 Thread）+ MyRunnable（实现 Runnable）+ 多线程分段求和
 * 先把同包的 MyThread、MyRunnable 按 TODO 补全，再运行本类。
 */
public class J13Thread {

    /**
     * 用 threadCount 个线程并行计算 data 所有元素之和。
     * 要求：把数组尽量平均切成 threadCount 段，每个线程只负责自己那一段；
     *       主线程等待全部线程结束后再汇总返回。
     * 边界：data 为 null 或长度为 0 返回 0；threadCount <= 0 当成 1；
     *       threadCount 大于数组长度时，多出来的线程可以什么都不做（或把线程数截到数组长度）。
     */
    public static long sumWithThreads(final int[] data, int threadCount) throws InterruptedException {
        // TODO: 提示——定义内部类 SumTask extends Thread（或 implements Runnable），持有 start、end、sum；
        //       主线程 start() 全部线程 → join() 全部线程 → 累加每个线程的 sum。
        //       每个线程只写自己的 sum 字段，避免多个线程同时改同一个变量。
        return 0L;
    }

    public static void main(String[] args) throws Exception {
        Check.begin("J13 线程入门：MyThread / MyRunnable / 分段求和");

        // ---------- 方式一：继承 Thread ----------
        MyThread t1 = new MyThread("T1", 100);
        t1.start();
        t1.join();
        Check.eq("MyThread(100) 的结果", t1.getResult(), 5050);
        Check.eq("MyThread 运行在名为 T1 的线程上", t1.getRunThreadName(), "T1");

        MyThread t2 = new MyThread("T2", 10);
        t2.start();
        t2.join();
        Check.eq("MyThread(10) 的结果", t2.getResult(), 55);
        Check.eq("MyThread 运行在名为 T2 的线程上", t2.getRunThreadName(), "T2");

        // 直接调用 run()：只是普通方法调用，不会开新线程，运行线程还是 main
        MyThread direct = new MyThread("T-DIRECT", 10);
        direct.run();
        Check.eq("直接调用 run() 不开新线程，仍在当前线程执行",
                direct.getRunThreadName(), Thread.currentThread().getName());
        Check.eq("直接调用 run() 结果仍然是 55", direct.getResult(), 55);

        // ---------- 方式二：实现 Runnable ----------
        MyRunnable runnable = new MyRunnable(100);
        Thread r1 = new Thread(runnable, "R1");
        r1.start();
        r1.join();
        Check.eq("MyRunnable(100) 的结果", runnable.getResult(), 5050);
        Check.eq("MyRunnable 运行在名为 R1 的线程上", runnable.getRunThreadName(), "R1");

        MyRunnable runnable2 = new MyRunnable(10);
        Thread r2 = new Thread(runnable2, "R2");
        r2.start();
        r2.join();
        Check.eq("MyRunnable(10) 的结果", runnable2.getResult(), 55);
        Check.eq("MyRunnable 运行在名为 R2 的线程上", runnable2.getRunThreadName(), "R2");

        // ---------- 多线程分段求和 ----------
        int[] data = new int[1000];
        for (int i = 0; i < data.length; i++) {
            data[i] = i + 1;
        }
        Check.eq("1~1000 用 4 个线程求和", sumWithThreads(data, 4), 500500L);
        Check.eq("1~1000 用 1 个线程求和", sumWithThreads(data, 1), 500500L);
        Check.eq("1~1000 用 8 个线程求和", sumWithThreads(data, 8), 500500L);
        Check.eq("空数组返回 0", sumWithThreads(new int[0], 4), 0L);
        Check.eq("null 返回 0", sumWithThreads(null, 4), 0L);
        Check.eq("threadCount <= 0 当成 1", sumWithThreads(new int[]{1, 2, 3}, 0), 6L);
        Check.eq("线程数大于数组长度", sumWithThreads(new int[]{1, 2}, 5), 3L);

        Check.end();
    }
}
