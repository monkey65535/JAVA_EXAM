package com.practice.ch10;

import java.util.function.Function;

/**
 * J10-3 泛型练习：Result<T>（文档：“泛型可以限制集合中数据的类型……我们也可以写一个要求指定泛型的类”）。
 * 泛型 T 表示 data 的类型，由调用方决定；以后学 Spring Boot 时的统一响应对象就是这个思路。
 */
public class Result<T> {
    private boolean success;
    private T data;
    private String message;

    private Result(boolean success, T data, String message) {
        // TODO 1: 给三个成员变量赋值
    }

    /** 成功结果：success = true，message = "ok" */
    public static <T> Result<T> ok(T data) {
        // TODO 2
        return null;
    }

    /** 失败结果：success = false，data = null */
    public static <T> Result<T> fail(String message) {
        // TODO 3
        return null;
    }

    /**
     * TODO 4: 成功时用 mapper 把 data 转成另一种类型 R，返回新的成功结果；
     *         失败时原样返回失败结果（success=false、message 不变、data 为 null）。
     * 提示：Function<T,R> 的转换方法是 mapper.apply(data)。
     */
    public <R> Result<R> map(Function<T, R> mapper) {
        return null;
    }

    public boolean isSuccess() {
        return success;
    }

    public T getData() {
        return data;
    }

    public String getMessage() {
        return message;
    }
}
