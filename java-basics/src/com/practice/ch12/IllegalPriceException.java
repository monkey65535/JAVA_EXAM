package com.practice.ch12;

/**
 * Java-12 自定义异常（非受检异常）：价格不合法时抛出。
 * 对照 OutOfStockException：继承 Exception 的是受检异常（调用方必须处理或声明 throws），
 * 继承 RuntimeException 的是运行时异常（不需要强制捕获）。
 *
 * TODO：把 super(); 改成 super("非法价格: " + price);
 */
public class IllegalPriceException extends RuntimeException {
    private final double price;

    public IllegalPriceException(double price) {
        super(); // TODO: 改成 super("非法价格: " + price);
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}
