package com.practice.ch06;

/**
 * J06 练习：不可继承的类（对应 Java-6「final 关键字」）。
 * 文档原话：public final class JueDaiJiaRen —— 这个类不可以使用 extends 继承。
 *
 * TODO：给本类加上 final 关键字（改成 public final class SealedRule）。
 * 改完后可以自己试一下新建 class BadRule extends SealedRule，观察编译错误后删掉 BadRule。
 */
public class SealedRule {

    public int maxBorrowDays() {
        return 30;
    }
}
