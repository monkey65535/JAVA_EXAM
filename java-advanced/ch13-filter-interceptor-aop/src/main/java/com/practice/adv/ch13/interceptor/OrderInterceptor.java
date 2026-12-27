package com.practice.adv.ch13.interceptor;

import com.practice.adv.ch13.trace.OrderRecorder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class OrderInterceptor implements HandlerInterceptor {

    private final OrderRecorder recorder;

    public OrderInterceptor(OrderRecorder recorder) {
        this.recorder = recorder;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // TODO E13-2: recorder.add("interceptor-pre")，返回 true
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
                           ModelAndView modelAndView) {
        // TODO E13-2: recorder.add("interceptor-post")
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
                                Exception ex) {
        // TODO E13-2: recorder.add("interceptor-complete")
    }
}
