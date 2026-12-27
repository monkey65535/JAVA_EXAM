package com.practice.adv.ch09.web;

import com.practice.adv.ch09.core.exception.BusinessException;
import com.practice.adv.ch09.core.model.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/ok")
    public ApiResponse<String> ok() {
        return ApiResponse.success("数据");
    }

    @GetMapping("/biz")
    public ApiResponse<String> biz() {
        throw new BusinessException(40001, "余额不足");
    }

    @GetMapping("/unknown")
    public ApiResponse<String> unknown() {
        throw new IllegalStateException("boom");
    }
}
