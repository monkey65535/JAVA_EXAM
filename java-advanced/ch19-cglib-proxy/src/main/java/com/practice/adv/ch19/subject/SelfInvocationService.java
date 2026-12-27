package com.practice.adv.ch19.subject;

public class SelfInvocationService {

    public String outer() {
        return "outer->" + this.inner();
    }

    public String inner() {
        return "inner";
    }
}
