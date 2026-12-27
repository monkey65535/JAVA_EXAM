package com.practice.adv.ch19.subject;

public class UserService {

    public String hello(String name) {
        return "hello " + name;
    }

    public final String finalHello(String name) {
        return "final " + name;
    }

    public static String staticHello() {
        return "static";
    }

    @SuppressWarnings("unused")
    private String secret() {
        return "secret";
    }
}
