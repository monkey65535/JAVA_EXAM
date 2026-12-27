package com.practice.ch07;

/**
 * J07 练习：按天计费的罚款规则（继承抽象类 AbstractFineRule）。
 * TODO：实现 calc(int overdueDays)：逾期 <= 0 天返回 0；否则返回 天数 × dailyRate。
 * 小实验：把 @Override 和方法名 calc 删掉/改错，观察编译器如何用红色波浪线提示你。
 */
public class DailyFineRule extends AbstractFineRule {

    public DailyFineRule(double dailyRate) {
        super(dailyRate);
    }

    @Override
    public double calc(int overdueDays) {
        // TODO
        return 0.0;
    }
}
