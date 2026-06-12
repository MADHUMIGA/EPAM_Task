package com.epam.campus;

/**
 * Abstraction for Payment Methods
 */

public abstract class Payment{
    private int balance;

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        if(balance<=0){
            throw new IllegalArgumentException("Balance must be positive");
        }
        this.balance = balance;
    }

    public final void DoProcessPayment(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid payment amount");
        }
        if (balance < amount) {
            System.out.println("Payment failed: Insufficient balance");
            return;
        }
        processPayment(amount); //invoked as this.processPayment();
    }
        public abstract void processPayment (int amount);
}

/**
 * Subclasses must implement {@link #processPayment(int)}
 * to define their specific CreditCardPayment processing logic.
 *
 */
class CreditCardPayment extends Payment{

    @Override
    public void processPayment(int amount) {
         setBalance(getBalance()-amount);
         System.out.println("Credit Card payment successful: ₹" + amount);
    }
}


/**
 * Subclasses must implement {@link #processPayment(int)}
 * to define their specific PayPalPayment processing logic.
 *
 */
class PayPalPayment extends Payment{

    @Override
    public void processPayment(int amount) {
            setBalance(getBalance()-amount);
            System.out.println("PayPal payment successful: ₹" + amount);
    }
}
