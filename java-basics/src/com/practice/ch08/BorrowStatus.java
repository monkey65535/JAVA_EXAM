package com.practice.ch08;

/**
 * J08 · Java-8 枚举：借阅状态（enum 是“变异的类”，用于更方便地定义复合型常量）。
 * TODO：
 *   1) 构造方法里把 code、label 赋值给成员变量（final 字段必须在构造方法里赋值）；
 *   2) 实现 fromCode：遍历 values() 找到 code 相同的枚举项返回，找不到返回 null。
 */
public enum BorrowStatus {
    BORROWED(0, "借阅中"),
    RETURNED(1, "已归还"),
    OVERDUE(2, "逾期");

    private final int code;
    private final String label;

    private BorrowStatus(int code, String label) {
        // TODO: this.code = code; this.label = label;
        this.code = 0;
        this.label = "";
    }

    public int getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    /** 根据 code 找枚举项，找不到返回 null。提示：BorrowStatus[] all = values(); */
    public static BorrowStatus fromCode(int code) {
        // TODO
        return null;
    }
}
