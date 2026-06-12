package com.epam.campus;

public class Main {
    public static void main(String[] args) {
       Payment credit= new CreditCardPayment();
       credit.setBalance(5000);
       credit.DoProcessPayment(4000);
       System.out.println("Remaining credit balance: " +credit.getBalance());

        Payment paypal= new PayPalPayment();
        paypal.setBalance(50);
        paypal.DoProcessPayment(20);
        System.out.println("Remaining paypal balance: " +paypal.getBalance());
    }
}
