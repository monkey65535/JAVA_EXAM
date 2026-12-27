package com.practice.adv.ch07.core.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ApiResponse", description = "接口统一响应对象")
public class ApiResponse<T> {

    @Schema(description = "响应码")
    private Integer code;

    @Schema(description = "消息")
    private String message;

    @Schema(description = "数据")
    private T data;

    // TODO E07-1: 返回 code / message / data 按参数设置的成功响应
    public static <T> ApiResponse<T> success(Integer code, String message, T data) {
        return null;
    }

    // TODO E07-2: 等价于 success(200, "成功", data)
    public static <T> ApiResponse<T> success(T data) {
        return null;
    }

    // TODO E07-3: 等价于 success(null)，即 data 为 null 的成功响应
    public static <T> ApiResponse<T> success() {
        return null;
    }

    // TODO E07-4: 返回 code / message 按参数设置、data 为 null 的失败响应
    public static <T> ApiResponse<T> failed(Integer code, String message) {
        return null;
    }

    // TODO E07-5: 等价于 failed(500, message)
    public static <T> ApiResponse<T> failed(String message) {
        return null;
    }

    // TODO E07-6: 等价于 failed(500, "系统错误")
    public static <T> ApiResponse<T> failed() {
        return null;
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
