package org.example.com_sub_foodie_payment.functions;

public class OrderDto {

    private String orderId;
    private int amount;
    private String status;

    public OrderDto() {}

    public OrderDto(String orderId, int amount, String status) {
        this.orderId = orderId;
        this.amount = amount;
        this.status = status;
    }


    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}