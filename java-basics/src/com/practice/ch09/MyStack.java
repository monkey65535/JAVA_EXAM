package com.practice.ch09;

/**
 * Java-9 数据结构 · 栈：后进先出（LIFO），文档比喻“类似炮弹”。
 * 用数组实现；约定：栈为空时 pop() 和 peek() 返回 -1。
 */
public class MyStack {
    private final int[] data = new int[16];
    private int size = 0;

    /** 入栈：放到当前末尾 */
    public void push(int value) {
        // TODO
    }

    /** 出栈并返回栈顶元素；空栈返回 -1 */
    public int pop() {
        // TODO
        return -1;
    }

    /** 只看栈顶元素（不删除）；空栈返回 -1 */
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
