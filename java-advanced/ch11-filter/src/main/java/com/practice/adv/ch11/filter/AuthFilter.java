package com.practice.adv.ch11.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Order(1)
@Component
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        // TODO E11-1: 从请求头 x-user-token 读取 token：
        //   token == null 时：调用 ApiResponse.response(response, ApiResponse.failed(401, "未登录")) 并 return（不放行）
        //   token != null 时：filterChain.doFilter(servletRequest, servletResponse) 放行
        // 提示：需要 import com.practice.adv.ch11.core.model.ApiResponse;
        filterChain.doFilter(servletRequest, servletResponse);
    }
}
