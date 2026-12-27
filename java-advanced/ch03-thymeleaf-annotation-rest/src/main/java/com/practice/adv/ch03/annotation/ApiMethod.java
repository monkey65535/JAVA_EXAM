package com.practice.adv.ch03.annotation;

// TODO E03-1: 给注解加上三个元注解
//   @Target(ElementType.METHOD)
//   @Retention(RetentionPolicy.RUNTIME)
//   @Documented
public @interface ApiMethod {

    // 接口名称
    String name() default "";

    // 描述
    String description() default "";
}
