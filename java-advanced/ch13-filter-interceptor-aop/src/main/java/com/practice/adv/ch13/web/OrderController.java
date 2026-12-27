package com.practice.adv.ch13.web;

import com.practice.adv.ch13.trace.OrderRecorder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderRecorder recorder;
    private final OrderService orderService;

    public OrderController(OrderRecorder recorder, OrderService orderService) {
        this.recorder = recorder;
        this.orderService = orderService;
    }

    @GetMapping("/flow")
    public String flow() {
        recorder.add("controller");
        return orderService.doWork();
    }
}
