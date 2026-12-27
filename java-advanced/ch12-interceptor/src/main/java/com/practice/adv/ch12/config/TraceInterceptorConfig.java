package com.practice.adv.ch12.config;

import com.practice.adv.ch12.interceptor.TraceInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class TraceInterceptorConfig implements WebMvcConfigurer {

    private final TraceInterceptor traceInterceptor;

    public TraceInterceptorConfig(TraceInterceptor traceInterceptor) {
        this.traceInterceptor = traceInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // TODO E12-4: 注册 traceInterceptor：
        //   addPathPatterns("/**")、excludePathPatterns("/api/skip")、order(1)
    }
}
