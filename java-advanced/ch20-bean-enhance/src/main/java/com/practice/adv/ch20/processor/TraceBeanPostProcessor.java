package com.practice.adv.ch20.processor;

import com.practice.adv.ch20.bean.TraceTarget;
import com.practice.adv.ch20.trace.TraceRecorder;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

@Component
public class TraceBeanPostProcessor implements BeanPostProcessor {

    private final TraceRecorder recorder;

    public TraceBeanPostProcessor(TraceRecorder recorder) {
        this.recorder = recorder;
    }

    // TODO E20-4: 如果 bean instanceof TraceTarget，则 recorder.add("before:" + beanName)；最后 return bean
    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) {
        return bean;
    }

    // TODO E20-4: 如果 bean instanceof TraceTarget，则 recorder.add("after:" + beanName)；最后 return bean
    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) {
        return bean;
    }
}
