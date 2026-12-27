package com.practice.adv.ch20.bean;

import org.springframework.stereotype.Component;

@Component
public class LifecycleBean {

    private boolean initialized = false;

    // TODO E20-3: 加上 @PostConstruct 注解，并在方法里把 initialized 设为 true
    //   import jakarta.annotation.PostConstruct;
    public void init() {
    }

    public boolean isInitialized() {
        return initialized;
    }
}
