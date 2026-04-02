package org.ex.orderservice.entity;

import java.time.LocalDateTime;

public class Order {

    String orderId;
    String amount;

    String userId;

    LocalDateTime createTime;

    String status;



    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    String productId;

    public Order() {}
    public Order(String orderId, String amount, String userId, LocalDateTime createTime, String status) {
        this.orderId = orderId;
        this.amount = amount;
        this.userId = userId;
        this.createTime = createTime;
        this.status = status;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
