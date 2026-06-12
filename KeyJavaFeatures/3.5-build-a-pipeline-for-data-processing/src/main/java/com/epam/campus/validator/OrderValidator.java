package com.epam.campus.validator;

import com.epam.campus.model.Order;

public class OrderValidator {

    private static final String INVALID_ORDER_ID_MSG = "Order ID cannot be null or empty";

    /**
     * Validates the order object.
     *
     * @param order Order to validate
     */
    public static void validateOrder(Order order) {
        if (order == null || order.getOrderId() == null || order.getOrderId().trim().isEmpty()) {
            throw new IllegalArgumentException(INVALID_ORDER_ID_MSG);
        }
    }
}