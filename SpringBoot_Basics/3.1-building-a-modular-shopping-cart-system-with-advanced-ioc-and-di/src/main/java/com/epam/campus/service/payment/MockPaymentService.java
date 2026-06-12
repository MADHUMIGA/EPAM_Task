package com.epam.campus.service.payment;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;


public class MockPaymentService implements PaymentService{
    @PostConstruct
    public void init() {
        System.out.println("MockPaymentService initialized (DEV mode)");
    }

    @Override
    public void pay(double amount) {
        System.out.println("Mock payment of ₹" + amount);
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("MockPaymentService shutting down");
    }
}
