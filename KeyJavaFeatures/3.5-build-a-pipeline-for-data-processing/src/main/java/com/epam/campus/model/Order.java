package com.epam.campus.model;

public class Order {
    private String orderId;
    private boolean isCancelled;

    public Order(String orderId, boolean isCancelled) {
        this.orderId = orderId;
        this.isCancelled = isCancelled;
    }

    public String getOrderId() {
        return orderId;
    }

    public boolean isCancelled() {
        return isCancelled;
    }
}


