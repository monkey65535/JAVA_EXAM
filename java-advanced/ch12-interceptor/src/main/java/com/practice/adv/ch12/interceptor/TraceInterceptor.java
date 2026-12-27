package com.practice.adv.ch12.interceptor;

import com.practice.adv.ch12.trace.TraceRecorder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class TraceInterceptor implements HandlerInterceptor {

    private final TraceRecorder recorder;

    public TraceInterceptor(TraceRecorder recorder) {
        this.recorder = recorder;
    }

    // TODO E12-1: preHandle 中：
    //   - 把 handler 强转为 HandlerMethod，拿到方法上的 ApiMethod 注解
    //   - 有注解：recorder.add("pre:" + apiMethod.name())；无注解：recorder.add("pre:no-annotation")
    //   - 返回 true 放行
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        return true;
    }

    // TODO E12-2: postHandle 中 recorder.add("post")
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
                           ModelAndView modelAndView) throws Exception {
    }

    // TODO E12-3: afterCompletion 中 recorder.add("complete")
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
                                Exception ex) throws Exception {
    }
}
