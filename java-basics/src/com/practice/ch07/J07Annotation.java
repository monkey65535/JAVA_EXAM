package com.practice.ch07;

import com.practice.common.Check;

/**
 * J07-3 · 注解（Annotation）
 * 文档原话：注解用来标记在类上或者方法上，对类或方法做进一步描述或者处理。
 *   @Override  表示重写方法（若方法名拼错，编译器会报错提醒）
 *   @Deprecated 表示方法已过期，如果标记在类上表示类已过期不建议使用
 *
 * 任务：给下面的 legacyFine 方法加上 @Deprecated 注解（写在方法签名上面一行），
 *       加完后本类自测里的反射检查会通过。
 */
public class J07Annotation {

    /**
     * 旧版罚款规则（已过期，保留只是为了兼容老代码）：每逾期 1 天 0.5 元。
     * TODO: 在 public static double legacyFine 上方加上 @Deprecated
     */
    public static double legacyFine(int days) {
        return days <= 0 ? 0.0 : days * 0.5;
    }

    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
        Check.begin("J07 注解：@Deprecated / @Override");

        try {
            Deprecated annotation = J07Annotation.class
                    .getMethod("legacyFine", int.class)
                    .getAnnotation(Deprecated.class);
            Check.isTrue("legacyFine 方法上已标记 @Deprecated", annotation != null);
        } catch (NoSuchMethodException e) {
            Check.isTrue("找到 legacyFine 方法", false);
        }

        Check.near("被标记 @Deprecated 的方法仍可调用", legacyFine(10), 5.0);

        // @Override 的验证：J07Abstract 的 DailyFineRule 必须真正重写父类抽象方法才能编译通过；
        // 这里顺手确认一下重写后的方法仍按父类引用调用（多态）。
        AbstractFineRule rule = new DailyFineRule(0.5);
        Check.near("@Override 重写后的多态调用", rule.calc(4), 2.0);

        Check.end();
    }
}
