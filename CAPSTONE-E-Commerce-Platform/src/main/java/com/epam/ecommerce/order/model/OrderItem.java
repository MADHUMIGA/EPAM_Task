package com.epam.ecommerce.order.model;

public class OrderItem {

    private final String productName;
    private final double priceAtPurchase;
    private final int quantity;

    public OrderItem(String productName,
                     double priceAtPurchase,
                     int quantity) {
        this.productName = productName;
        this.priceAtPurchase = priceAtPurchase;
        this.quantity = quantity;
    }

    public String getProductName() {
        return productName;
    }

    public double getPriceAtPurchase() {
        return priceAtPurchase;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubtotal() {
        return priceAtPurchase * quantity;
    }
}
