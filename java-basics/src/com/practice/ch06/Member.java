package com.practice.ch06;

/**
 * Java-6 继承：父类 Member。
 * 文档原话：A extends B 表示 A 继承 B，B 类中的 protected 和 public 修饰的属性和方法会被继承下来。
 */
public class Member {
    protected String name;
    protected int borrowCount;

    public Member(String name, int borrowCount) {
        this.name = name;
        this.borrowCount = borrowCount;
    }

    /** 普通会员原价，折扣率 1.0；子类可以重写这个方法来改变折扣 */
    public double discountRate() {
        return 1.0;
    }

    /** 应付金额 = 金额 × 折扣率（运行时调用哪个 discountRate 看真实对象 → 多态） */
    public double pay(double amount) {
        return amount * discountRate();
    }

    public String getName() {
        return name;
    }

    public int getBorrowCount() {
        return borrowCount;
    }
}
