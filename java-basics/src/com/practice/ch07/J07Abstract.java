package com.practice.ch07;

import com.practice.common.Check;

/**
 * J07-1 · 抽象类（abstract）+ 重写（Override）+ 多态
 * 先把同包的 DailyFineRule.java 按 TODO 补全，再运行本类。
 */
public class J07Abstract {

    public static void main(String[] args) {
        Check.begin("J07 抽象类与重写");

        AbstractFineRule rule = new DailyFineRule(0.5);
        Check.near("子类实现抽象方法 calc(10)", rule.calc(10), 5.0);
        Check.near("子类实现抽象方法 calc(0)", rule.calc(0), 0.0);
        Check.near("多次逾期每天累加 calc(6)", rule.calc(6), 3.0);

        Check.near("父类具体方法 calcWithCap(100, 50) 封顶", rule.calcWithCap(100, 50.0), 50.0);
        Check.near("父类具体方法 calcWithCap(10, 50) 不封顶", rule.calcWithCap(10, 50.0), 5.0);
        Check.near("负数天数经 calcWithCap 也是 0", rule.calcWithCap(-5, 50.0), 0.0);

        AbstractFineRule vipRule = new DailyFineRule(0.8);
        Check.near("父类引用指向不同子类对象（多态）", vipRule.calc(10), 8.0);

        Check.end();
    }
}
