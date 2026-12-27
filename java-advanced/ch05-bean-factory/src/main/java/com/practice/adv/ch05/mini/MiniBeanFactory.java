package com.practice.adv.ch05.mini;

import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;

import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 迷你版 Bean 工厂：按文档的思路实现 Bean 注册、单例缓存、依赖注入。
 */
public class MiniBeanFactory {

    // Bean 实例池：beanName -> 实例
    private final ConcurrentHashMap<String, Object> INSTANCES = new ConcurrentHashMap<>();

    // Bean 的类信息：beanName -> Class
    private final ConcurrentHashMap<String, Class<?>> BEANS = new ConcurrentHashMap<>();

    /**
     * TODO E05-1: 把 beanName 与 clazz 存入 BEANS
     */
    public void registerBean(String beanName, Class<?> clazz) {
        // TODO
    }

    /**
     * TODO E05-1 ~ E05-4:
     * 1. 先从 INSTANCES 取，取到直接返回（实现单例）
     * 2. 取不到则从 BEANS 拿类信息，为 null 时抛 new RuntimeException("Bean " + beanName + " 未定义")
     * 3. 通过无参构造反射创建实例：clazz.getDeclaredConstructor().newInstance()
     * 4. 遍历字段：对带 @Autowired 或 @Resource 注解的字段，
     *    setAccessible(true)，递归 getBean(field.getName()) 拿到依赖，再 field.set(bean, 依赖)
     * 5. 把实例放入 INSTANCES 后返回
     */
    public Object getBean(String beanName) throws Exception {
        return null;
    }
}
