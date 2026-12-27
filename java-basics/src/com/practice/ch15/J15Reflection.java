package com.practice.ch15;

import com.practice.ch05.Book;
import com.practice.common.Check;
import java.lang.reflect.Field;
import java.util.Arrays;

/**
 * J15-2 · Java-15 反射
 * 文档原话：反射是 Java 提供的一种动态创建实例的机制，Spring IOC 就用到了反射来实现实例的统一管理。
 * 依赖提醒：本练习会反射创建并操作 J05 的 Book，请先把 ch05 的 Book 补全。
 */
public class J15Reflection {

    static class Sample {
        private int stock;
        private String title;
        private double price;
    }

    /**
     * 根据类名（含包名）用反射创建实例，调用无参构造方法。
     * 找不到类、没有无参构造或构造失败时，统一抛出 RuntimeException（把原异常包进去）。
     * 提示：Class.forName(className).getDeclaredConstructor().newInstance()
     */
    public static Object createInstance(String className) {
        // TODO
        return null;
    }

    /**
     * 用反射调用 target 的 public 方法 methodName，参数类型为 paramTypes、参数为 args，返回方法返回值。
     * 提示：target.getClass().getMethod(methodName, paramTypes).invoke(target, args)
     */
    public static Object invoke(Object target, String methodName, Class<?>[] paramTypes, Object[] args)
            throws Exception {
        // TODO
        return null;
    }

    /**
     * 返回 clazz 自己声明的字段名（不含继承来的），按字段名字典序升序；没有字段返回长度为 0 的数组。
     * 提示：clazz.getDeclaredFields() → 取 getName() → Arrays.sort
     */
    public static String[] declaredFieldNames(Class<?> clazz) {
        // TODO
        return new String[0];
    }

    public static void main(String[] args) throws Exception {
        Check.begin("J15 反射：动态创建实例 / 调用方法 / 查看字段");

        Object obj = createInstance("com.practice.ch05.Book");
        Check.isTrue("反射创建 com.practice.ch05.Book 实例", obj instanceof Book);

        if (obj instanceof Book) {
            Book book = (Book) obj;
            invoke(book, "setTitle", new Class<?>[]{String.class}, new Object[]{"三体"});
            Check.eq("反射调用 setTitle 后，用普通方法 getTitle 读取", book.getTitle(), "三体");

            Object title = invoke(book, "getTitle", new Class<?>[0], new Object[0]);
            Check.eq("反射调用 getTitle", title, "三体");
        } else {
            Check.eq("反射调用 setTitle 后，用普通方法 getTitle 读取", null, "三体");
            Check.eq("反射调用 getTitle", null, "三体");
        }

        Object upper = invoke("hello", "toUpperCase", new Class<?>[0], new Object[0]);
        Check.eq("反射调用 JDK 方法 String.toUpperCase", upper, "HELLO");

        Check.eq("declaredFieldNames(Sample) 按字典序",
                Arrays.toString(declaredFieldNames(Sample.class)), "[price, stock, title]");
        Check.eq("declaredFieldNames(Object.class) 长度为 0",
                declaredFieldNames(Object.class).length, 0);

        // 反射看 Book 自己声明的字段（应当和数据库 book 表的字段对得上）
        String[] bookFields = declaredFieldNames(Book.class);
        Check.eq("Book 声明了 6 个字段", bookFields.length, 6);
        Check.isTrue("Book 字段包含 isbn 和 stock",
                Arrays.asList(bookFields).contains("isbn") && Arrays.asList(bookFields).contains("stock"));

        Check.end();
    }
}
