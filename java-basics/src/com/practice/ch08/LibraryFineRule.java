package com.practice.ch08;

/**
 * J08 练习：图书馆罚款规则（implements FineRule）。
 * TODO：实现 fine(int overdueDays)：逾期 <= 0 天返回 0；否则每天 0.5 元，单笔封顶 50 元。
 * 提示：Math.min(overdueDays * 0.5, 50.0)。
 */
public class LibraryFineRule implements FineRule {

    @Override
    public double fine(int overdueDays) {
        // TODO
        return 0.0;
    }
}
