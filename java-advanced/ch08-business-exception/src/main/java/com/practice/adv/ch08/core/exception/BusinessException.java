package com.practice.adv.ch08.core.exception;

/**
 * 业务异常
 */
public class BusinessException extends RuntimeException {

    // 错误码
    private Integer code;

    public BusinessException(Integer code, String message) {
        // TODO E08-1: 调用父类构造器把 message 传给 RuntimeException，并把 code 保存下来
        this.code = null;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }
}
