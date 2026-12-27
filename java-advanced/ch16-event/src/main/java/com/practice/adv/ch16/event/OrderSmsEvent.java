package com.practice.adv.ch16.event;

/**
 * 事件对象：用来传递“下单短信通知”的数据。
 */
public class OrderSmsEvent {

    private Integer orderId;

    public OrderSmsEvent(Integer orderId) {
        this.orderId = orderId;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    @Override
    public String toString() {
        return "OrderSmsEvent{orderId=" + orderId + "}";
    }
}
