package com.practice.adv.ch19.proxy;

import org.springframework.cglib.proxy.Enhancer;
import org.springframework.cglib.proxy.MethodInterceptor;

public class CglibProxyFactory {

    /**
     * TODO E19-1: 使用 Enhancer 动态生成子类代理：
     *   1) enhancer.setSuperclass(superClass)
     *   2) enhancer.setCallback(interceptor)
     *   3) return (T) enhancer.create()
     */
    @SuppressWarnings("unchecked")
    public static <T> T create(Class<T> superClass, MethodInterceptor interceptor) {
        return null;
    }
}
