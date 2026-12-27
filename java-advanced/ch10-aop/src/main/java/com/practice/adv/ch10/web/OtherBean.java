package com.practice.adv.ch10.web;

import org.springframework.stereotype.Component;

/**
 * 不在 com.practice.adv.ch10.service 包下，用来看切点是否只匹配 service 包。
 */
@Component
public class OtherBean {
    public String helper() {
        return "helper";
    }
}
