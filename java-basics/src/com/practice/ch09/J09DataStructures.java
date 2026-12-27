package com.practice.ch09;

import com.practice.common.Check;

/**
 * J09 · Java-9 数据结构：数组实现栈 / 队列、单向链表、树（菜单树遍历）
 * 先把同包的 MyStack、MyQueue、MyLinkedList 按 TODO 补全，并实现本类的 treeSize / treeDepth。
 */
public class J09DataStructures {

    /**
     * 递归计算树的节点总数；node 为 null 返回 0。
     * 提示：1 + 每个子树的节点数之和。
     */
    public static int treeSize(MenuNode node) {
        // TODO
        return 0;
    }

    /**
     * 递归计算树的高度（根节点深度为 0，叶子节点深度为 0）；node 为 null 返回 -1。
     * 示例：根 → 子节点 的深度是 1；根 → 子节点 → 孙节点 的深度是 2。
     */
    public static int treeDepth(MenuNode node) {
        // TODO
        return -1;
    }

    public static void main(String[] args) {
        Check.begin("J09 数据结构：栈 / 队列 / 链表 / 树");

        // ---------- 栈：后进先出 ----------
        MyStack stack = new MyStack();
        Check.isTrue("栈初始为空", stack.isEmpty());
        Check.eq("空栈 peek 返回 -1", stack.peek(), -1);
        Check.eq("空栈 pop 返回 -1", stack.pop(), -1);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        Check.eq("栈 size=3", stack.size(), 3);
        Check.isTrue("栈非空", !stack.isEmpty());
        Check.eq("栈 peek 是最后放入的 3", stack.peek(), 3);
        Check.eq("栈 pop 弹出 3", stack.pop(), 3);
        Check.eq("栈 pop 弹出 2", stack.pop(), 2);
        Check.eq("弹两次后 size=1", stack.size(), 1);
        stack.push(9);
        Check.eq("再 push 9 后 pop 是 9", stack.pop(), 9);
        Check.eq("最后剩下 1", stack.pop(), 1);
        Check.isTrue("全部弹出后栈为空", stack.isEmpty());

        // ---------- 队列：先进先出 ----------
        MyQueue queue = new MyQueue();
        Check.isTrue("队列初始为空", queue.isEmpty());
        Check.eq("空队列 poll 返回 -1", queue.poll(), -1);
        Check.eq("空队列 peek 返回 -1", queue.peek(), -1);
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        Check.eq("队列 size=3", queue.size(), 3);
        Check.eq("队列 peek 是最先放入的 1", queue.peek(), 1);
        Check.eq("队列 poll 取出 1", queue.poll(), 1);
        Check.eq("队列 poll 取出 2", queue.poll(), 2);
        queue.offer(4);
        Check.eq("取出后再入队 4，size=2", queue.size(), 2);
        Check.eq("队列 poll 取出 3", queue.poll(), 3);
        Check.eq("队列 poll 取出 4", queue.poll(), 4);
        Check.isTrue("全部取出后队列为空", queue.isEmpty());

        // ---------- 单向链表 ----------
        MyLinkedList list = new MyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        Check.eq("链表 size=3", list.size(), 3);
        Check.eq("链表 get(0)", list.get(0), 10);
        Check.eq("链表 get(2)", list.get(2), 30);
        Check.eq("链表 get(3) 越界返回 -1", list.get(3), -1);
        Check.eq("链表 get(-1) 越界返回 -1", list.get(-1), -1);
        Check.eq("删除下标 1 返回 20", list.removeAt(1), 20);
        Check.eq("删除后 size=2", list.size(), 2);
        Check.eq("删除后 get(1) 变成 30", list.get(1), 30);
        Check.eq("删除头节点返回 10", list.removeAt(0), 10);
        Check.eq("删头后 get(0) 是 30", list.get(0), 30);
        Check.eq("removeAt(5) 越界返回 -1", list.removeAt(5), -1);

        // ---------- 树：后台菜单结构 ----------
        MenuNode root = new MenuNode(3, "系统管理");
        MenuNode user = new MenuNode(4, "用户管理");
        MenuNode role = new MenuNode(5, "角色管理");
        role.addChild(new MenuNode(10, "授权"));
        MenuNode menu = new MenuNode(6, "菜单管理");
        root.addChild(user);
        root.addChild(role);
        root.addChild(menu);

        Check.eq("treeSize(root) = 5", treeSize(root), 5);
        Check.eq("treeDepth(root) = 2", treeDepth(root), 2);
        Check.eq("叶子节点 treeSize = 1", treeSize(new MenuNode(99, "叶子")), 1);
        Check.eq("叶子节点 treeDepth = 0", treeDepth(new MenuNode(99, "叶子")), 0);
        Check.eq("null 节点 treeSize = 0", treeSize(null), 0);
        Check.eq("null 节点 treeDepth = -1", treeDepth(null), -1);

        Check.end();
    }
}
