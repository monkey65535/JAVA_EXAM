package com.practice.adv.ch19;

import com.practice.adv.ch19.proxy.CglibProxyFactory;
import com.practice.adv.ch19.proxy.JdkProxyFactory;
import com.practice.adv.ch19.subject.Greeting;
import com.practice.adv.ch19.subject.GreetingImpl;
import com.practice.adv.ch19.subject.SelfInvocationService;
import com.practice.adv.ch19.subject.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.cglib.proxy.Enhancer;
import org.springframework.cglib.proxy.MethodInterceptor;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Ch19ProxyTest {

    @Test
    void e19_1_cglib_proxy_should_intercept_public_method() {
        List<String> calls = new ArrayList<>();
        MethodInterceptor interceptor = (obj, method, args, proxy) -> {
            calls.add(method.getName() + ":" + (args != null && args.length > 0 ? args[0] : "-"));
            Object result = proxy.invokeSuper(obj, args);
            if ("hello".equals(method.getName())) {
                return "proxy:" + result;
            }
            return result;
        };

        UserService proxy = CglibProxyFactory.create(UserService.class, interceptor);
        assertNotNull(proxy, "E19-1: create 返回了 null，用 Enhancer 创建代理对象");
        assertEquals("proxy:hello tom", proxy.hello("tom"), "public 方法应被代理拦截");
        assertEquals(List.of("hello:tom"), calls);
        assertNotEquals(UserService.class, proxy.getClass(), "代理对象应是 UserService 的动态子类");
    }

    @Test
    void e19_1_final_method_cannot_be_overridden_so_it_is_not_intercepted() {
        List<String> calls = new ArrayList<>();
        MethodInterceptor interceptor = (obj, method, args, proxy) -> {
            calls.add(method.getName());
            return proxy.invokeSuper(obj, args);
        };
        UserService proxy = CglibProxyFactory.create(UserService.class, interceptor);
        assertNotNull(proxy, "E19-1: create 返回了 null");
        assertEquals("final tom", proxy.finalHello("tom"));
        assertTrue(calls.isEmpty(), "final 方法不能被继承重写，因此不会被代理拦截，实际调用: " + calls);
    }

    @Test
    void e19_2_jdk_proxy_should_intercept_interface_method() throws Exception {
        List<String> calls = new ArrayList<>();
        GreetingImpl target = new GreetingImpl();
        InvocationHandler handler = (proxy, method, args) -> {
            calls.add(method.getName() + ":" + args[0]);
            Object result = method.invoke(target, args);
            return "jdk:" + result;
        };
        Greeting proxy = JdkProxyFactory.create(Greeting.class, handler);
        assertNotNull(proxy, "E19-2: create 返回了 null，使用 Proxy.newProxyInstance");
        assertTrue(Proxy.isProxyClass(proxy.getClass()), "JDK 动态代理生成的是实现接口的代理类");
        assertEquals("jdk:hi tom", proxy.hi("tom"));
        assertEquals(List.of("hi:tom"), calls);
        assertNull(Greeting.class.getAnnotation(Deprecated.class));
        assertThrows(IllegalArgumentException.class,
                () -> JdkProxyFactory.create(UserService.class, handler),
                "JDK 动态代理只能代理接口，传入普通类应抛出 IllegalArgumentException");
    }

    @Test
    void e19_3_proxy_self_invocation_is_not_intercepted() {
        List<String> calls = new ArrayList<>();
        SelfInvocationService target = new SelfInvocationService();
        Enhancer enhancer = new Enhancer();
        enhancer.setSuperclass(SelfInvocationService.class);
        enhancer.setCallback((MethodInterceptor) (obj, method, args, proxy) -> {
            calls.add(method.getName());
            return method.invoke(target, args);
        });
        SelfInvocationService proxy = (SelfInvocationService) enhancer.create();

        assertEquals("outer->inner", proxy.outer());
        assertEquals(List.of("outer"), calls,
                "this.inner() 直接调用目标对象自身的方法，不经过代理，所以不会被拦截（@Async / @Transactional 失效的原因）");
    }
}
