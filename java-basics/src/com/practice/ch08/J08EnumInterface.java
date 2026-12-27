package com.practice.ch08;

import com.practice.common.Check;

/**
 * J08 · Java-8 枚举 + 接口
 * 先把同包的 BorrowStatus.java 和 LibraryFineRule.java 按 TODO 补全，再运行本类。
 */
public class J08EnumInterface {

    public static void main(String[] args) {
        Check.begin("J08 枚举与接口");

        Check.eq("枚举常量个数", BorrowStatus.values().length, 3);
        Check.eq("BORROWED.getCode()", BorrowStatus.BORROWED.getCode(), 0);
        Check.eq("BORROWED.getLabel()", BorrowStatus.BORROWED.getLabel(), "借阅中");
        Check.eq("RETURNED.getCode()", BorrowStatus.RETURNED.getCode(), 1);
        Check.eq("RETURNED.getLabel()", BorrowStatus.RETURNED.getLabel(), "已归还");
        Check.eq("OVERDUE.getCode()", BorrowStatus.OVERDUE.getCode(), 2);
        Check.eq("OVERDUE.getLabel()", BorrowStatus.OVERDUE.getLabel(), "逾期");
        Check.eq("fromCode(1) -> RETURNED", BorrowStatus.fromCode(1), BorrowStatus.RETURNED);
        Check.eq("fromCode(99) -> null", BorrowStatus.fromCode(99), null);
        Check.eq("valueOf(\"BORROWED\")", BorrowStatus.valueOf("BORROWED"), BorrowStatus.BORROWED);

        // 接口只定义规范，具体规则由实现类给出；接口引用可以指向任意实现类（多态）
        FineRule rule = new LibraryFineRule();
        Check.near("fine(10) = 5.0", rule.fine(10), 5.0);
        Check.near("fine(200) 封顶 50.0", rule.fine(200), 50.0);
        Check.near("fine(100) 正好 50.0", rule.fine(100), 50.0);
        Check.near("fine(0) = 0", rule.fine(0), 0.0);
        Check.near("fine(-1) = 0", rule.fine(-1), 0.0);

        Check.end();
    }
}
