package com.epam.campus;


public class TransactionManager {

    private final Account account;

    public TransactionManager(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account reference cannot be null.");
        }
        this.account = account;
    }

    public void processWithdrawal(double amount) throws Exception {
        account.withdraw(amount);
    }

    public void processDeposit(double amount) throws Exception {
        account.deposit(amount);
    }
}
