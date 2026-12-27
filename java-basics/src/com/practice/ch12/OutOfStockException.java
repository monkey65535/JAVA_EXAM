package com.practice.ch12;

/**
 * Java-12 自定义异常（受检异常）：库存不足时抛出。
 * 文档原话：自定义异常主要就是两个地方——
 *   1) 继承 Exception 或者 RuntimeException；
 *   2) 在构造方法中使用 super(message) 初始化父类。
 *
 * TODO：把构造方法里的 super(); 改成 super("库存不足: " + bookTitle);
 */
public class OutOfStockException extends Exception {
    private final String bookTitle;

    public OutOfStockException(String bookTitle) {
        super(); // TODO: 改成 super("库存不足: " + bookTitle);
        this.bookTitle = bookTitle;
    }

    public String getBookTitle() {
        return bookTitle;
    }
}
