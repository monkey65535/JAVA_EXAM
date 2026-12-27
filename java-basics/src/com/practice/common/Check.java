package com.practice.common;

/**
 * 极简自测工具：不依赖 JUnit，JDK 8 就能跑。
 * 这个类不需要修改。
 */
public final class Check {
    private static int sectionPassed = 0;
    private static int sectionFailed = 0;
    private static int totalPassed = 0;
    private static int totalFailed = 0;

    private Check() {
    }

    public static void begin(String title) {
        sectionPassed = 0;
        sectionFailed = 0;
        System.out.println();
        System.out.println("=== " + title + " ===");
    }

    public static void eq(String caseName, Object actual, Object expected) {
        boolean ok = (actual == null) ? (expected == null) : actual.equals(expected);
        record(caseName, ok, expected, actual);
    }

    public static void isTrue(String caseName, boolean condition) {
        record(caseName, condition, true, condition);
    }

    public static void near(String caseName, double actual, double expected) {
        boolean ok = Math.abs(actual - expected) < 0.0001;
        record(caseName, ok, expected, actual);
    }

    private static void record(String caseName, boolean ok, Object expected, Object actual) {
        if (ok) {
            sectionPassed++;
            System.out.println("  [PASS] " + caseName);
        } else {
            sectionFailed++;
            System.out.println("  [FAIL] " + caseName + " -> 期望: " + expected + "，实际: " + actual);
        }
    }

    public static void end() {
        totalPassed += sectionPassed;
        totalFailed += sectionFailed;
        System.out.println("--- 本节: " + sectionPassed + " 通过, " + sectionFailed + " 未通过 ---");
    }

    public static void printTotal() {
        System.out.println();
        System.out.println("================ 总成绩: " + totalPassed + " 通过 / " + totalFailed + " 未通过 ================");
        if (totalFailed > 0) {
            System.out.println("还有未通过的用例：先看每个 [FAIL] 的期望值和实际值，再回去改 TODO。");
        } else {
            System.out.println("全部通过！把代码发给我做一次 code review，看看可读性和边界处理。");
        }
    }
}
