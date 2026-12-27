package com.practice.ch11;

import com.practice.common.Check;

/**
 * J11-1 · Java-11 字符串
 * 文档原话：“+”拼接字符串会产生临时字符串，大量拼接时要注意消除这些临时字符串：
 *   StringBuilder：非线程安全，如果字符串拼接与线程无关，使用这个；
 *   StringBuffer ：线程安全，如果拼接与线程有关，使用这个。
 */
public class J11String {

    /**
     * 反转字符串。示例："abc" -> "cba"；"" -> ""
     */
    public static String reverse(String s) {
        // TODO: String 不可变，用 StringBuilder 的 reverse()
        return s;
    }

    /**
     * 手机号脱敏：11 位手机号隐藏中间 4 位；null 或长度不是 11 的原样返回。
     * 示例："13800000001" -> "138****0001"
     */
    public static String maskMobile(String mobile) {
        // TODO: 先判空和长度；substring(0, 3) + "****" + substring(7)
        return mobile;
    }

    /**
     * 统计字符 c 在 s 中出现的次数；s 为 null 返回 0。
     */
    public static int countChar(String s, char c) {
        // TODO
        return 0;
    }

    /**
     * 用 StringBuilder 把 parts 用 sep 连接成字符串；parts 为 null 或空返回 ""。
     * 示例：{"三体","活着","围城"} 用 "、" 连接 -> "三体、活着、围城"
     */
    public static String joinWithBuilder(String[] parts, String sep) {
        // TODO: 注意分隔符只加在“不是第一个”的元素前面
        return "";
    }

    /**
     * 用 StringBuffer 实现同样的连接（线程安全版本，适合多线程场景）。
     */
    public static String joinWithBuffer(String[] parts, String sep) {
        // TODO
        return "";
    }

    public static void main(String[] args) {
        Check.begin("J11 字符串：StringBuilder / StringBuffer");

        Check.eq("reverse(\"abc\")", reverse("abc"), "cba");
        Check.eq("reverse(\"\")", reverse(""), "");
        Check.eq("reverse(\"红楼梦\")", reverse("红楼梦"), "梦楼红");

        Check.eq("maskMobile 正常", maskMobile("13800000001"), "138****0001");
        Check.eq("maskMobile 长度不足", maskMobile("12345"), "12345");
        Check.eq("maskMobile null", maskMobile(null), null);

        Check.eq("countChar(\"hello world\", 'l')", countChar("hello world", 'l'), 3);
        Check.eq("countChar(\"\", 'a')", countChar("", 'a'), 0);
        Check.eq("countChar(null, 'a')", countChar(null, 'a'), 0);

        Check.eq("joinWithBuilder 三个", joinWithBuilder(new String[]{"三体", "活着", "围城"}, "、"),
                "三体、活着、围城");
        Check.eq("joinWithBuilder 一个", joinWithBuilder(new String[]{"三体"}, "、"), "三体");
        Check.eq("joinWithBuilder 空数组", joinWithBuilder(new String[]{}, "、"), "");
        Check.eq("joinWithBuilder null", joinWithBuilder(null, "、"), "");

        Check.eq("joinWithBuffer 三个", joinWithBuffer(new String[]{"三体", "活着", "围城"}, "、"),
                "三体、活着、围城");
        Check.eq("joinWithBuffer 一个", joinWithBuffer(new String[]{"三体"}, "、"), "三体");
        Check.eq("joinWithBuffer 空数组", joinWithBuffer(new String[]{}, "、"), "");
        Check.eq("joinWithBuffer null", joinWithBuffer(null, "、"), "");

        Check.end();
    }
}
