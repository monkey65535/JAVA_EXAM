package com.practice.ch02;

import com.practice.common.Check;

/**
 * J02 · Java-2 数据类型 & 类型转换
 * 文档对应：
 *   · 八种基本类型：byte(1字节) short(2) int(4) long(8) float(4) double(8) char(2) boolean
 *   · 取值范围与类成员默认值：整型 0、long 0L、float 0.0f、double 0.0d、char '\u0000'、boolean false
 *   · 值标记：L 表示 long、D 表示 double、F 表示 float
 *   · 双引号 "" 表示字符串，单引号 '' 表示字符
 *   · boolean 不能与数字互相转换
 */
public class J02DataTypes {

    // 下面这些成员变量故意不初始化，用来看“类成员默认值”（对照文档表格里的默认值列）
    private static byte defByte;
    private static short defShort;
    private static int defInt;
    private static long defLong;
    private static float defFloat;
    private static double defDouble;
    private static char defChar;
    private static boolean defBool;

    /**
     * 返回 单价(分) × 数量 的总价(分)；即使两个 int 都很大也不能溢出。
     * 示例：totalFen(19900, 3) -> 59700；totalFen(1000000000, 3) -> 3000000000
     * 提示：先把一个操作数转成 long 再相乘（long 范围比 int 大得多）。
     */
    public static long totalFen(int priceFen, int count) {
        // TODO
        return 0L;
    }

    /**
     * 把“分”格式化成带 ¥、保留两位小数的字符串。
     * 示例：formatPrice(1234) -> "¥12.34"；formatPrice(100) -> "¥1.00"；formatPrice(5) -> "¥0.05"
     * 提示：int 的 / 和 %；分只有一位时要补 0。
     */
    public static String formatPrice(int fen) {
        // TODO
        return "";
    }

    /**
     * 返回字符 c 的下一个 Unicode 字符。
     * 示例：nextChar('a') -> 'b'；nextChar('A') -> 'B'
     * 提示：char 可以直接参与算术运算，最后强转回 char。
     */
    public static char nextChar(char c) {
        // TODO
        return c;
    }

    /**
     * 把两个 int 相加后强制转换成 byte 返回，用来观察 byte 的溢出。
     * 示例：addAsByte(1, 2) -> 3；addAsByte(100, 100) -> -56（byte 范围是 -128 ~ 127）
     * 提示：直接写 (byte) (a + b)。
     */
    public static byte addAsByte(int a, int b) {
        // TODO
        return 0;
    }

    /**
     * 按顺序返回上面八个成员变量的默认值的拼接字符串，格式：
     * "0,0,0,0,0.0,0.0,0,false"   （char 默认值打印成整数 0）
     * 提示：不要给字段赋值，直接拼 defByte + "," + defShort + ... + (int) defChar + "," + defBool。
     */
    public static String defaultValues() {
        // TODO
        return "";
    }

    public static void main(String[] args) {
        Check.begin("J02 数据类型与类型转换");

        Check.eq("totalFen(19900, 3)", totalFen(19900, 3), 59700L);
        Check.eq("totalFen(1000000000, 3) 不溢出", totalFen(1000000000, 3), 3000000000L);

        Check.eq("formatPrice(1234)", formatPrice(1234), "¥12.34");
        Check.eq("formatPrice(100)", formatPrice(100), "¥1.00");
        Check.eq("formatPrice(5)", formatPrice(5), "¥0.05");
        Check.eq("formatPrice(0)", formatPrice(0), "¥0.00");

        Check.eq("nextChar('a')", nextChar('a'), 'b');
        Check.eq("nextChar('A')", nextChar('A'), 'B');

        Check.eq("addAsByte(1, 2)", addAsByte(1, 2), (byte) 3);
        Check.eq("addAsByte(100, 100) 溢出为 -56", addAsByte(100, 100), (byte) -56);

        Check.eq("八种基本类型的类成员默认值", defaultValues(), "0,0,0,0,0.0,0.0,0,false");

        Check.end();
    }
}
