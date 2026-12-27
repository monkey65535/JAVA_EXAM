package com.practice.adv.ch19.proxy;

import java.lang.reflect.InvocationHandler;

public class JdkProxyFactory {

    /**
     * TODO E19-2: 使用 JDK 动态代理生成实现 interfaceType 的代理对象：
     *   Proxy.newProxyInstance(interfaceType.getClassLoader(), new Class<?>[]{interfaceType}, handler)
     */
    @SuppressWarnings("unchecked")
    public static <T> T create(Class<T> interfaceType, InvocationHandler handler) {
        return null;
    }
}
