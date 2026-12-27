package com.practice.ch08;

/**
 * J08 · Java-8 接口：用于定义规范（关键字 interface）。
 * 接口里的方法默认是 public abstract，实现类必须实现它们。
 */
public interface FineRule {

    /** 根据逾期天数计算罚款金额（元） */
    double fine(int overdueDays);
}
