package com.practice.adv.ch09.core.exception;

import com.practice.adv.ch09.core.model.ApiResponse;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionAdvice {

    // TODO E09-2: 加上 @ExceptionHandler(BusinessException.class)
    //   打印堆栈（e.printStackTrace()），然后写回：
    //   ApiResponse.response(response, ApiResponse.failed(e.getCode(), e.getMessage()))
    public void handleBusinessException(BusinessException e, HttpServletResponse response) {
    }

    // TODO E09-3: 加上 @ExceptionHandler(Throwable.class)
    //   打印堆栈，然后写回：ApiResponse.response(response, ApiResponse.failed("未知错误"))
    public void handleThrowable(Throwable e, HttpServletResponse response) {
    }
}
