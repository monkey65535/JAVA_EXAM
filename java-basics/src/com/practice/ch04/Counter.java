package com.practice.ch04;

/**
 * J04 练习：计数器（对应 Java-4「类 & 面向对象」「修饰符」）
 *   · 类可以理解为印钞版，提供属性和方法；new 出来的对象叫实例。
 *   · private 属性只能在类内部访问，外部通过 public 方法访问。
 *   · 实例属性 count：每个 Counter 对象各自一份；
 *     静态属性 totalCreated：所有对象共享一份，用来记录总共 new 了多少个 Counter。
 */
public class Counter {
    private int count;
    private static int totalCreated;

    public Counter() {
        // TODO: 每 new 一个 Counter，静态属性 totalCreated 加 1
    }

    /** count 加 1 */
    public void increment() {
        // TODO
    }

    /** 返回当前实例的 count */
    public int getCount() {
        // TODO
        return 0;
    }

    /** 返回总共创建过多少个 Counter 实例（静态方法，通过类名调用） */
    public static int getTotalCreated() {
        return totalCreated;
    }
}
