package com.practice.ch07;

/**
 * Java-7 抽象类：abstract 标记抽象类和抽象方法。
 * 文档原话：抽象的方法会硬性要求子类实现；如果子类不实现，子类也要继续用 abstract 标记为抽象类。
 */
public abstract class AbstractFineRule {
    protected final double dailyRate;

    public AbstractFineRule(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    /** 抽象方法：没有方法体，子类必须实现 */
    public abstract double calc(int overdueDays);

    /** 具体方法：父类定义通用流程（调用抽象方法 + 封顶），子类不用重复写 */
    public double calcWithCap(int overdueDays, double max) {
        return Math.min(calc(overdueDays), max);
    }
}
