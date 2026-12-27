package com.practice.adv.ch09.core.exception;

/**
 * 业务异常（上一章已写好，这里直接使用）。
 */
public class BusinessException extends RuntimeException {

    private Integer code;

    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }
}
