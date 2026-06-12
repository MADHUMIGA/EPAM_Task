package com.epam.campus;



public abstract class BaseAccount implements Account {

    protected double balance;

    protected void validateAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }

    @Override
    public double getBalance() {
        return balance;
    }
}
