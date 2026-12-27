package com.practice.ch06;

import com.practice.common.Check;
import java.lang.reflect.Modifier;

/**
 * J06 · Java-6 继承（extends、protected 继承、方法重写、多态、final 不可继承）
 * 先把同包的 VipMember.java 和 SealedRule.java 按 TODO 补全，再运行本类。
 */
public class J06Inheritance {

    public static void main(String[] args) {
        Check.begin("J06 继承：extends / 重写 / 多态 / final");

        VipMember vip = new VipMember("李四", 5);
        Check.eq("子类继承了父类 protected 属性 name", vip.getName(), "李四");
        Check.eq("子类继承了父类 protected 属性 borrowCount", vip.getBorrowCount(), 5);
        Check.near("子类重写了 discountRate()", vip.discountRate(), 0.8);
        Check.near("子类复用父类的 pay()，用的是重写后的折扣", vip.pay(100.0), 80.0);

        // 父类引用指向子类对象：多态
        Member up = new VipMember("王五", 1);
        Check.near("多态：Member 引用调用 pay(100)", up.pay(100.0), 80.0);
        Check.isTrue("up 的真实类型是 VipMember", up instanceof VipMember);
        Check.isTrue("up 同时也是 Member", up instanceof Member);

        Member normal = new Member("张三", 2);
        Check.near("普通 Member 原价", normal.pay(100.0), 100.0);
        Check.near("普通 Member discountRate()", normal.discountRate(), 1.0);

        Check.isTrue("SealedRule 被 final 修饰（不可被继承）",
                Modifier.isFinal(SealedRule.class.getModifiers()));
        Check.eq("SealedRule 方法可正常调用", new SealedRule().maxBorrowDays(), 30);

        Check.end();
    }
}
