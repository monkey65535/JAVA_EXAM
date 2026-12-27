package com.practice.adv.ch13.filter;

import com.practice.adv.ch13.trace.OrderRecorder;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Order(1)
@Component
public class OrderFilter implements Filter {

    private final OrderRecorder recorder;

    public OrderFilter(OrderRecorder recorder) {
        this.recorder = recorder;
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        // TODO E13-1: 放行前 recorder.add("filter-before")；放行后 recorder.add("filter-after")
        chain.doFilter(request, response);
    }
}
