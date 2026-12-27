package com.practice.adv.ch13.aspect;

import com.practice.adv.ch13.trace.OrderRecorder;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OrderAspect {

    private final OrderRecorder recorder;

    public OrderAspect(OrderRecorder recorder) {
        this.recorder = recorder;
    }

    // TODO E13-4: 加 @Before("execution(* com.practice.adv.ch13.web.OrderService.*(..))")，
    //             方法体内 recorder.add("aspect-before")
    public void before() {
    }

    // TODO E13-4: 加 @After("execution(* com.practice.adv.ch13.web.OrderService.*(..))")，
    //             方法体内 recorder.add("aspect-after")
    public void after() {
    }
}
