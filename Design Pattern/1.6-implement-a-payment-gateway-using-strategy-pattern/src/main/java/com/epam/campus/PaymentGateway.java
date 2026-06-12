package com.epam.campus;

public class PaymentGateway {

    private PaymentStrategy paymentStrategy;

    // Set the strategy dynamically
    public void setPaymentStrategy(PaymentStrategy paymentStrategy){
        this.paymentStrategy=paymentStrategy;
    }

    // Delegate payment to strategy
    public void pay(int amount){
        if(paymentStrategy==null){
            throw new IllegalStateException("Payment strategy not set");
        }
        paymentStrategy.pay(amount);
    }
}
