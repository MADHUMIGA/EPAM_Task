package com.epam.campus.service;

public class StripePaymentService implements PaymentService{
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing ₹" + amount + " via Stripe");
    }
}
