package com.practice.adv.ch09.core.model;

import jakarta.servlet.http.HttpServletResponse;

/**
 * 统一响应对象（上一章已写好，这里直接使用）。
 */
public class ApiResponse<T> {

    private Integer code;
    private String message;
    private T data;

    public static <T> ApiResponse<T> success(Integer code, String message, T data) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setCode(code);
        response.setMessage(message);
        response.setData(data);
        return response;
    }

    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.success(200, "成功", data);
    }

    public static <T> ApiResponse<T> success() {
        return ApiResponse.success(null);
    }

    public static <T> ApiResponse<T> failed(Integer code, String message) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setCode(code);
        response.setMessage(message);
        return response;
    }

    public static <T> ApiResponse<T> failed(String message) {
        return ApiResponse.failed(500, message);
    }

    public static <T> ApiResponse<T> failed() {
        return ApiResponse.failed(500, "系统错误");
    }

    /**
     * TODO E09-1: 直接通过 HttpServletResponse 写出 JSON 响应：
     *   1) 设置响应头 content-type 为 application/json;charset=UTF-8
     *   2) 用 com.alibaba.fastjson.JSON.toJSONString(apiResponse) 序列化，
     *      按 UTF-8 编码写入 response.getOutputStream()
     */
    public static void response(HttpServletResponse response, ApiResponse<?> apiResponse) {
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
