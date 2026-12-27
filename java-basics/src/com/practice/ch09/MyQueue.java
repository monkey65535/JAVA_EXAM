package com.practice.ch09;

/**
 * Java-9 数据结构 · 队列：先进先出（FIFO），文档比喻“类似子弹”。
 * 用数组实现（循环队列）；约定：队列为空时 poll() 和 peek() 返回 -1。
 */
public class MyQueue {
    private final int[] data = new int[16];
    private int head = 0;
    private int tail = 0;
    private int size = 0;

    /** 入队（放到队尾） */
    public void offer(int value) {
        // TODO: data[tail] = value; tail = (tail + 1) % data.length; size++;
    }

    /** 出队（从队头取出并删除）；空队列返回 -1 */
    public int poll() {
        // TODO: head = (head + 1) % data.length; size--;
        return -1;
    }

    /** 只看队头元素（不删除）；空队列返回 -1 */
    public int peek() {
        // TODO
        return -1;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}
