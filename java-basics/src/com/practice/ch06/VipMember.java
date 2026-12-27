package com.practice.ch06;

/**
 * J06 练习：VIP 会员（继承 Member，八折）。
 * 任务：
 *   1) 在 discountRate() 上补 @Override 注解（J07 会专门讲注解）；
 *   2) 让 discountRate() 返回 0.8。
 * 注意：父类 protected 的 name / borrowCount 在子类里可以直接用，也可以继续用 getName()。
 */
public class VipMember extends Member {

    public VipMember(String name, int borrowCount) {
        super(name, borrowCount);
    }

    public double discountRate() {
        // TODO: 返回 0.8
        return 0.0;
    }
}
