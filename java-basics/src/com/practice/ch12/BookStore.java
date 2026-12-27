package com.practice.ch12;

import java.util.HashMap;
import java.util.Map;

/**
 * J12 练习：书店库存（配合自定义异常）。
 * TODO：补全 borrow 和 setPrice。
 */
public class BookStore {
    private final Map<String, Integer> stock = new HashMap<String, Integer>();

    public BookStore() {
        stock.put("三体", 2);
        stock.put("MySQL必知必会", 0);
        stock.put("活着", 1);
    }

    public int getStock(String title) {
        Integer n = stock.get(title);
        return n == null ? 0 : n;
    }

    /**
     * 借书：
     *   1) count <= 0：抛 IllegalArgumentException；
     *   2) 书不存在 或 库存小于 count：抛 OutOfStockException（受检异常，方法上已声明 throws）；
     *   3) 成功则把库存减掉 count；抛异常时库存不能被改动。
     */
    public void borrow(String title, int count) throws OutOfStockException {
        // TODO
    }

    /**
     * 改价：price < 0 或 price > 10000 时抛 IllegalPriceException；合法价格直接通过。
     */
    public void setPrice(double price) {
        // TODO
    }
}
