package com.practice.adv.ch03.annotation;

/**
 * 用来演示自定义注解被反射读取的类（已写好，不用修改）。
 */
public class DemoApi {

    @ApiMethod(name = "查询用户", description = "按 ID 查询用户")
    public String findUser(int id) {
        return "user:" + id;
    }
}
