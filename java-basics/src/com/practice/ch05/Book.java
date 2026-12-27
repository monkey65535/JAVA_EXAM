package com.practice.ch05;

import java.util.Objects;

/**
 * J05 练习：实体类 Book（对应 Java-5「深入 class」）
 * 文档原话：实体类 = 和表结构一一对应的类。本类字段对应 MySQL 的 book 表：
 *   id, isbn, title, author, price, stock
 *
 * 任务（按 TODO 顺序补全）：
 *   1) 无参构造方法；2) 全参构造方法；3) getter / setter；
 *   4) toString()，格式必须与 J05DeepClass 里的期望一致；
 *   5) equals()：isbn 相同即认为同一本书（处理 this、null、非 Book、isbn 为 null）；
 *   6) hashCode()：和 equals 保持一致（只根据 isbn 计算）。
 */
public class Book {
    private int id;
    private String isbn;
    private String title;
    private String author;
    private double price;
    private int stock;

    /** TODO 1：无参构造方法（空实现即可） */
    public Book() {
    }

    /** TODO 2：全参构造方法，按字段顺序赋值 */
    public Book(int id, String isbn, String title, String author, double price, int stock) {
    }

    /** TODO 3：补全下面 6 组 getter / setter（现在是占位实现） */
    public int getId() {
        return 0;
    }

    public void setId(int id) {
    }

    public String getIsbn() {
        return null;
    }

    public void setIsbn(String isbn) {
    }

    public String getTitle() {
        return null;
    }

    public void setTitle(String title) {
    }

    public String getAuthor() {
        return null;
    }

    public void setAuthor(String author) {
    }

    public double getPrice() {
        return 0.0;
    }

    public void setPrice(double price) {
    }

    public int getStock() {
        return 0;
    }

    public void setStock(int stock) {
    }

    /**
     * TODO 4：重写 toString()，格式：
     * Book{id=1, isbn='9787020002207', title='红楼梦', author='曹雪芹', price=59.7, stock=6}
     */
    @Override
    public String toString() {
        return "";
    }

    /**
     * TODO 5：重写 equals：isbn 相同就认为两本书相等；this 直接 true；null / 非 Book 返回 false。
     * 提示：Objects.equals(a, b) 可安全比较可能为 null 的字符串。
     */
    @Override
    public boolean equals(Object o) {
        return false;
    }

    /** TODO 6：重写 hashCode，与 equals 保持一致（只根据 isbn 计算，例如 Objects.hash(isbn)）。 */
    @Override
    public int hashCode() {
        return 0;
    }
}
