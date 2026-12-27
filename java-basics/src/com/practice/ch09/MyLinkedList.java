package com.practice.ch09;

/**
 * Java-9 数据结构 · 单向链表：文档说它“查询速度慢，插入速度快”。
 * 用节点（Node：值 + next 指针）串起来；约定越界时 get / removeAt 返回 -1。
 */
public class MyLinkedList {

    private static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    private Node head;
    private Node tail;
    private int size = 0;

    /** 在链表尾部追加一个元素 */
    public void addLast(int value) {
        // TODO: 空链表时 head = tail = 新节点；否则 tail.next = 新节点; tail = 新节点; 最后 size++
    }

    /** 返回下标 index 处的值（从 0 开始）；越界返回 -1 */
    public int get(int index) {
        // TODO: 从 head 往后走 index 步
        return -1;
    }

    /** 删除下标 index 处的节点，返回被删除的值；越界返回 -1 */
    public int removeAt(int index) {
        // TODO: 分三种情况——删头、删尾、删中间（注意 head / tail 的更新）
        return -1;
    }

    public int size() {
        return size;
    }
}
