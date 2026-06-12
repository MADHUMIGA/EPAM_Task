package com.epam.campus;


public interface Account {
    void deposit(double amount) throws Exception;
    void withdraw(double amount) throws Exception;
    double getBalance();
}
