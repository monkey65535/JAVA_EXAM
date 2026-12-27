package com.practice.ch04;

import com.practice.common.Check;

/**
 * J04 · Java-4 类 & 面向对象（类、实例、new、修饰符）
 * 先把同包的 Counter.java 按 TODO 补全，再运行本类。
 * 修饰符访问范围（对照文档里的表格）：
 *   private  同类可以；同包、子类、任何类都不行
 *   （不写） 同类、同包可以；不同包的子类、任何类不行
 *   protected 同类、同包、不同包的子类可以；任何类不行
 *   public   任何类都可以
 */
public class J04ClassObject {

    public static void main(String[] args) {
        Check.begin("J04 类与对象：类、实例、static");

        Counter c1 = new Counter();
        c1.increment();
        c1.increment();

        Counter c2 = new Counter();
        c2.increment();

        Check.eq("c1 的实例属性独立", c1.getCount(), 2);
        Check.eq("c2 的实例属性独立", c2.getCount(), 1);
        Check.eq("静态属性被所有实例共享", Counter.getTotalCreated(), 2);
        Check.isTrue("c1 和 c2 是两个不同的实例", c1 != c2);
        Check.isTrue("c1 的类是 Counter", c1.getClass() == Counter.class);

        Check.end();
    }
}
