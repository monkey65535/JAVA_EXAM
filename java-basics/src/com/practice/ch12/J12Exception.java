package com.practice.ch12;

import com.practice.common.Check;
import java.io.FileNotFoundException;
import java.text.ParseException;

/**
 * J12 · Java-12 异常处理
 * 文档异常体系（从 Throwable 往下）：
 *   Throwable
 *   ├── Error（系统级错误，环境层面，例如内存不够）
 *   │     ├── OutOfMemoryError
 *   │     └── NoClassDefFoundError
 *   └── Exception
 *         ├── RuntimeException（运行时异常，运行时才发现：NullPointerException、
 *         │                     IndexOutOfBoundsException、NumberFormatException）
 *         └── 非运行时异常（需要强制捕获：FileNotFoundException、ParseException）
 *
 * 先把同包的 OutOfStockException、IllegalPriceException、BookStore 按 TODO 补全，再运行本类。
 */
public class J12Exception {

    /**
     * 按文档的异常体系给 throwable 分类，返回以下三个字符串之一：
     *   "Error"、"运行时异常"、"受检异常"
     * 提示：instanceof 判断顺序——Error → RuntimeException → 其余 Exception。
     */
    public static String classify(Throwable throwable) {
        // TODO
        return "";
    }

    /**
     * 安全除法：返回 a / b；b 为 0 时捕获 ArithmeticException 返回 -1。
     * 提示：try { return a / b; } catch (ArithmeticException e) { return -1; }
     */
    public static int safeDivide(int a, int b) {
        // TODO
        return 0;
    }

    /**
     * 验证 try / catch / finally 的执行顺序：
     *   try 块里向 StringBuilder 追加 "try;" 然后 throw new IllegalStateException("boom");
     *   catch (IllegalStateException e) 里追加 "catch;"；
     *   finally 里追加 "finally;"；
     *   返回 sb.toString()。
     * 预期返回："try;catch;finally;"
     */
    public static String trace() {
        // TODO
        return "";
    }

    public static void main(String[] args) throws Exception {
        Check.begin("J12 异常：分类 / try-catch-finally / 自定义异常");

        Check.eq("OutOfMemoryError -> Error", classify(new OutOfMemoryError()), "Error");
        Check.eq("NullPointerException -> 运行时异常", classify(new NullPointerException()), "运行时异常");
        Check.eq("IndexOutOfBoundsException -> 运行时异常", classify(new IndexOutOfBoundsException()), "运行时异常");
        Check.eq("NumberFormatException -> 运行时异常", classify(new NumberFormatException("x")), "运行时异常");
        Check.eq("FileNotFoundException -> 受检异常", classify(new FileNotFoundException("x")), "受检异常");
        Check.eq("ParseException -> 受检异常", classify(new ParseException("x", 0)), "受检异常");
        Check.eq("自定义 OutOfStockException -> 受检异常", classify(new OutOfStockException("三体")), "受检异常");
        Check.eq("自定义 IllegalPriceException -> 运行时异常", classify(new IllegalPriceException(-1)), "运行时异常");

        Check.eq("safeDivide(10, 2)", safeDivide(10, 2), 5);
        Check.eq("safeDivide(-9, 3)", safeDivide(-9, 3), -3);
        Check.eq("safeDivide(7, 2) 整数除法", safeDivide(7, 2), 3);
        Check.eq("safeDivide(10, 0) 捕获异常返回 -1", safeDivide(10, 0), -1);

        Check.eq("try/catch/finally 执行顺序", trace(), "try;catch;finally;");

        // ---------- 自定义异常 + 业务方法 ----------
        BookStore store = new BookStore();
        store.borrow("三体", 1);
        Check.eq("借阅成功后库存从 2 变 1", store.getStock("三体"), 1);

        try {
            store.borrow("MySQL必知必会", 1);
            Check.isTrue("库存为 0 应抛出 OutOfStockException", false);
        } catch (OutOfStockException e) {
            Check.eq("OutOfStockException.getMessage()", e.getMessage(), "库存不足: MySQL必知必会");
            Check.eq("自定义字段 bookTitle", e.getBookTitle(), "MySQL必知必会");
        }
        Check.eq("借阅失败后库存不变", store.getStock("MySQL必知必会"), 0);

        try {
            store.borrow("三体", 5);
            Check.isTrue("借阅数量超过库存应抛出 OutOfStockException", false);
        } catch (OutOfStockException e) {
            Check.eq("超量借阅 message", e.getMessage(), "库存不足: 三体");
        }
        Check.eq("超量失败后库存不变", store.getStock("三体"), 1);

        try {
            store.borrow("不存在的书", 1);
            Check.isTrue("不存在的书应抛出 OutOfStockException", false);
        } catch (OutOfStockException e) {
            Check.eq("不存在的书 message", e.getMessage(), "库存不足: 不存在的书");
        }

        try {
            store.borrow("三体", 0);
            Check.isTrue("count <= 0 应抛出 IllegalArgumentException", false);
        } catch (IllegalArgumentException e) {
            Check.isTrue("count <= 0 抛出 IllegalArgumentException", true);
        }

        try {
            store.setPrice(-1);
            Check.isTrue("price < 0 应抛出 IllegalPriceException", false);
        } catch (IllegalPriceException e) {
            Check.eq("非法价格 message", e.getMessage(), "非法价格: -1.0");
            Check.near("自定义字段 price", e.getPrice(), -1.0);
        }
        try {
            store.setPrice(10001);
            Check.isTrue("price > 10000 应抛出 IllegalPriceException", false);
        } catch (IllegalPriceException e) {
            Check.eq("超上限价格 message", e.getMessage(), "非法价格: 10001.0");
        }
        store.setPrice(0);
        store.setPrice(10000);
        store.setPrice(59.7);
        Check.isTrue("合法价格不抛异常", true);

        Check.end();
    }
}
