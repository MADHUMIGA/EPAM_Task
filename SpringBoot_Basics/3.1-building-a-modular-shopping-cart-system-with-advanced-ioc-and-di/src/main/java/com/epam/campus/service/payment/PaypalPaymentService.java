package com.epam.campus.service.payment;

import org.springframework.stereotype.Component;


public class PaypalPaymentService implements PaymentService{
    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Paypal");
    }
}
