package com.epam.campus.service.payment;



public class CreditCardPaymentService implements PaymentService{
    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Credit Card");
    }
}
