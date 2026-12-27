package com.practice.adv.ch20.bean;

import com.practice.adv.ch20.trace.TraceRecorder;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

/**
 * 用来观察 BeanPostProcessor 与 @PostConstruct 的执行顺序（已写好，不用修改）。
 */
@Component
public class TraceTarget {

    private final TraceRecorder recorder;

    public TraceTarget(TraceRecorder recorder) {
        this.recorder = recorder;
    }

    @PostConstruct
    public void init() {
        recorder.add("init");
    }
}
