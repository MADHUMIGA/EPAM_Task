package com.epam.ecommerce.order.model;

import com.epam.ecommerce.product.model.Product;
import com.epam.ecommerce.user.model.User;

import java.util.*;

public class Order {
    private final int id;
    private final User user;
    private final List<OrderItem> items;
    private final double totalAmount ;

    public Order(int id, User user, List<OrderItem> items, double totalAmount) {
        this.id = id;
        this.user = user;
        this.items = List.copyOf(items);
        this.totalAmount = totalAmount;
    }

    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public List<OrderItem> getItems() { return items; }

    public double getTotalAmount() {
        return totalAmount;
    }



}
