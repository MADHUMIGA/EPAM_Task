package com.epam.campus;


public class SavingsAccount extends BaseAccount {

    public SavingsAccount(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.balance = initialBalance;
    }

    @Override
    public void deposit(double amount) throws Exception {
        validateAmount(amount);
        balance += amount;
    }

    @Override
    public void withdraw(double amount) throws Exception {
        validateAmount(amount);

        if (amount > balance) {
            throw new InsufficientFundsException(
                "Withdrawal failed: Requested ₹" + amount + 
                " but available balance is ₹" + balance
            );
        }

        balance -= amount;
    }
}

