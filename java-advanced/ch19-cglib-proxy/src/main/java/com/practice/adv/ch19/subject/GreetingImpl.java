package com.practice.adv.ch19.subject;

public class GreetingImpl implements Greeting {
    @Override
    public String hi(String name) {
        return "hi " + name;
    }
}
