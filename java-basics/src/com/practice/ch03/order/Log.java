package com.practice.ch03.order;

/**
 * J03 练习：order 包下的日志类（对应文档 Java-3 的 com.goldpankit.order.Log 示例）。
 * 注意第一行的 package：本类属于 com.practice.ch03.order 包。
 * 任务：
 *   1) 补全有参构造方法；
 *   2) 补全 format()，返回格式 "[INFO] 创建订单"（即 "[" + level + "] " + message）。
 */
public class Log {
    private String level;
    private String message;

    public Log() {
    }

    public Log(String level, String message) {
        // TODO: this.level = level; this.message = message;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    /** 返回格式："[INFO] 创建订单" */
    public String format() {
        // TODO
        return "";
    }
}
