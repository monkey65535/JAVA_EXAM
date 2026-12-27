package com.practice.ch07;

import com.practice.common.Check;

/**
 * J07-2 · 方法重载（Overload）
 * 文档原话：相同的方法名，不同的参数，就可以理解为重载方法，
 *   例如 String generate() 和 String generate(int)；
 *   但是 void generate() 和 String generate() 是不允许的（编译错误），重载只是参数的重载。
 */
public class J07Overload {

    /** 规则 1：每逾期 1 天 0.5 元；days <= 0 返回 0 */
    public static double calcFine(int days) {
        // TODO
        return 0.0;
    }

    /** 规则 2：每逾期 1 天按 dailyRate 元计算；days <= 0 返回 0 */
    public static double calcFine(int days, double dailyRate) {
        // TODO
        return 0.0;
    }

    /** 规则 3：按 dailyRate 计算，但最多不超过上限 max；days <= 0 返回 0 */
    public static double calcFine(int days, double dailyRate, double max) {
        // TODO: 提示——可以复用两参的 calcFine(days, dailyRate)，再用 Math.min
        return 0.0;
    }

    public static void main(String[] args) {
        Check.begin("J07 方法重载");

        Check.near("calcFine(10)", calcFine(10), 5.0);
        Check.near("calcFine(0)", calcFine(0), 0.0);
        Check.near("calcFine(-3)", calcFine(-3), 0.0);

        Check.near("calcFine(10, 0.8)", calcFine(10, 0.8), 8.0);
        Check.near("calcFine(-1, 0.8)", calcFine(-1, 0.8), 0.0);

        Check.near("calcFine(100, 0.8, 30)", calcFine(100, 0.8, 30.0), 30.0);
        Check.near("calcFine(10, 0.8, 30)", calcFine(10, 0.8, 30.0), 8.0);
        Check.near("calcFine(-5, 0.8, 30)", calcFine(-5, 0.8, 30.0), 0.0);

        Check.end();
    }
}
