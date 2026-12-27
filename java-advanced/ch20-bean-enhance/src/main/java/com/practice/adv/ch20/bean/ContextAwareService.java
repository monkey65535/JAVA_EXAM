package com.practice.adv.ch20.bean;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component
public class ContextAwareService implements ApplicationContextAware {

    private ApplicationContext applicationContext;

    // TODO E20-2: 在这个方法里保存 applicationContext（this.applicationContext = applicationContext;）
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
    }

    public ApplicationContext getApplicationContext() {
        return applicationContext;
    }
}
