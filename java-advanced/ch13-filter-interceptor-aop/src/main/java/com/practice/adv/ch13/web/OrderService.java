package com.practice.adv.ch13.web;

import com.practice.adv.ch13.trace.OrderRecorder;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRecorder recorder;

    public OrderService(OrderRecorder recorder) {
        this.recorder = recorder;
    }

    public String doWork() {
        recorder.add("service");
        return "ok";
    }
}
