package com.epam.campus;

import java.time.LocalDateTime;

public class Transaction {
    private final LocalDateTime timestamp;
    private final String type;
    private final double amount;
    private final double balanceAfter;

    public Transaction(String type, double amount, double balanceAfter) {
        this.timestamp = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    @Override
    public String toString() {
        return String.format("%s: $%.2f - Balance: $%.2f (%s)",
                type, amount, balanceAfter, timestamp);
    }
}
