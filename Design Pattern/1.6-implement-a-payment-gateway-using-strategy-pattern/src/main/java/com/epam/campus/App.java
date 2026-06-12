package com.epam.campus;

/**
 *  Implemented a Payment Gateway using Strategy Pattern
 */
public class App {
    public static void main(String[] args) {
        PaymentGateway gateway = new PaymentGateway();

        try {
            gateway.setPaymentStrategy(new CreditCardPayment("1234-5678-9876-5432"));
            gateway.pay(500);

            gateway.setPaymentStrategy(new PayPalPayment("madhu@example.com"));
            gateway.pay(1000);

            // Example of invalid payment to show exception
            gateway.setPaymentStrategy(new BitcoinPayment(""));
            gateway.pay(250);

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Payment failed: " + e.getMessage());
        }
    }
}
