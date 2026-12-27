package com.practice.ch05;

import com.practice.common.Check;

/**
 * J05 · Java-5 深入 class：实体类、构造方法、getter/setter、toString、equals、hashCode
 * 先把同包的 Book.java 按 TODO 补全，再运行本类。
 */
public class J05DeepClass {

    public static void main(String[] args) {
        Check.begin("J05 深入 class：Book 实体类");

        Book b = new Book(1, "9787020002207", "红楼梦", "曹雪芹", 59.7, 6);
        Check.eq("全参构造 + toString", b.toString(),
                "Book{id=1, isbn='9787020002207', title='红楼梦', author='曹雪芹', price=59.7, stock=6}");
        Check.eq("getId", b.getId(), 1);
        Check.eq("getIsbn", b.getIsbn(), "9787020002207");
        Check.eq("getTitle", b.getTitle(), "红楼梦");
        Check.eq("getAuthor", b.getAuthor(), "曹雪芹");
        Check.near("getPrice", b.getPrice(), 59.7);
        Check.eq("getStock", b.getStock(), 6);

        b.setTitle("红楼梦（修订版）");
        b.setAuthor("曹雪芹 高鹗");
        b.setPrice(62.5);
        b.setStock(5);
        Check.eq("setTitle", b.getTitle(), "红楼梦（修订版）");
        Check.eq("setAuthor", b.getAuthor(), "曹雪芹 高鹗");
        Check.near("setPrice", b.getPrice(), 62.5);
        Check.eq("setStock", b.getStock(), 5);

        Book sameIsbn = new Book(99, "9787020002207", "红楼梦（典藏版）", "曹雪芹", 99.0, 1);
        Book otherIsbn = new Book(2, "9787536692930", "三体", "刘慈欣", 23.0, 4);

        Check.isTrue("equals：isbn 相同即相等", b.equals(sameIsbn));
        Check.eq("hashCode：equals 相等则 hash 相同", b.hashCode(), sameIsbn.hashCode());
        Check.isTrue("equals：isbn 不同不相等", !b.equals(otherIsbn));
        Check.isTrue("equals：与 null 比较返回 false", !b.equals(null));
        Check.isTrue("equals：与非 Book 对象返回 false", !b.equals("9787020002207"));
        Check.isTrue("equals：自反性", b.equals(b));

        Book empty = new Book();
        empty.setId(3);
        empty.setIsbn("X-001");
        empty.setTitle("无字书");
        empty.setAuthor("佚名");
        empty.setPrice(1.0);
        empty.setStock(2);
        Check.eq("无参构造 + setter + toString", empty.toString(),
                "Book{id=3, isbn='X-001', title='无字书', author='佚名', price=1.0, stock=2}");

        Check.end();
    }
}
