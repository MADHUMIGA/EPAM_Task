package com.epam.campus.service;

/**
 * Abstraction for payment processing.
 */
public interface PaymentService {
    void processPayment(double amount);
}
