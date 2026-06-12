package com.epam.campus.service;

public class RazorpayPaymentService implements PaymentService{
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing ₹" + amount + " via Razorpay");
    }
}
