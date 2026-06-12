package com.epam.campus.service;

import com.epam.campus.model.Order;
import java.util.List;
import java.util.stream.Collectors;

public class OrderProcessor {

    /**
     * Processes orders: filters out cancelled orders, maps to order IDs, sorts, and collects.
     *
     * @param orders List of orders
     * @return List of processed order IDs
     */
    public List<String> processOrders(List<Order> orders) {
        if (orders == null) return null;

        return orders.stream()
                .filter(order -> !order.isCancelled())
                .map(Order::getOrderId)
                .sorted()
                .collect(Collectors.toList());
    }
}