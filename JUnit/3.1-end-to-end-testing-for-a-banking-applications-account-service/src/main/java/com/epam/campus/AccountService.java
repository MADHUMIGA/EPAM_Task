package com.epam.campus;

import java.util.ArrayList;
import java.util.List;

public class AccountService {
    private double balance;
    private final String accountNumber;
    private static final double MINIMUM_BALANCE = 100.00;
    private final List<Transaction> transactions;

    public AccountService(String accountNumber, double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
        addTransaction("INITIAL DEPOSIT", initialBalance);
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }

        balance += amount;
        addTransaction("DEPOSIT", amount);
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }

        if (amount > balance) {
            throw new IllegalStateException("Insufficient funds");
        }

        if ((balance - amount) < MINIMUM_BALANCE) {
            throw new IllegalStateException(
                    String.format("Minimum balance of $%.2f must be maintained", MINIMUM_BALANCE)
            );
        }

        balance -= amount;
        addTransaction("WITHDRAWAL", amount);
        return true;
    }

    private void addTransaction(String type, double amount) {
        transactions.add(new Transaction(type, amount, balance));
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public List<Transaction> getTransactionHistory() {
        return new ArrayList<>(transactions);
    }

    public String getAccountSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append(String.format("Account Summary for: %s\n", accountNumber));
        summary.append(String.format("Current Balance: $%.2f\n", balance));
        summary.append("\nRecent Transactions:\n");

        // Get last 5 transactions
        List<Transaction> recentTransactions =
                transactions.subList(Math.max(0, transactions.size() - 5), transactions.size());

        for (Transaction transaction : recentTransactions) {
            summary.append(transaction).append("\n");
        }

        return summary.toString();
    }
}
