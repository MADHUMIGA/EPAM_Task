package com.epam.campus;



public class BankingDemo {
    public static void main(String[] args) {
        try {
            Account account = new SavingsAccount(5000);
            TransactionManager tm = new TransactionManager(account);

            System.out.println("Initial Balance: ₹" + account.getBalance());

            tm.processDeposit(2000);
            System.out.println("After Deposit: ₹" + account.getBalance());

            tm.processWithdrawal(1500);
            System.out.println("After Withdrawal: ₹" + account.getBalance());

            // Trigger insufficient funds exception
            tm.processWithdrawal(7000);

        } catch (Exception e) {
            System.err.println("ERROR: " + e.getMessage());
        }
    }
}

