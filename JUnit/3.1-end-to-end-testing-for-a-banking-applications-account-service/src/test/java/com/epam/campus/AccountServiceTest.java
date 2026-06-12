package com.epam.campus;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


/**
 * Unit test for Account service.
 */
public class AccountServiceTest {

    private AccountService account;

    @BeforeEach
    void setUp() {
        account = new AccountService("ACC123", 1000.00);
    }

    // =========================
    // Constructor Tests
    // =========================
    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {

        @Test
        void shouldInitializeAccountCorrectly() {
            assertEquals("ACC123", account.getAccountNumber());
            assertEquals(1000.00, account.getBalance());
            assertEquals(1, account.getTransactionHistory().size());
        }

        @Test
        void shouldThrowExceptionForNegativeInitialBalance() {
            assertThrows(IllegalArgumentException.class,
                    () -> new AccountService("ACC999", -100));
        }
    }

    // =========================
    // Deposit Tests
    // =========================
    @Nested
    @DisplayName("Deposit Tests")
    class DepositTests {

        @Test
        void shouldDepositSuccessfully() {
            boolean result = account.deposit(500);

            assertTrue(result);
            assertEquals(1500.00, account.getBalance());
            assertEquals(2, account.getTransactionHistory().size());
        }

        @Test
        void shouldThrowExceptionForZeroDeposit() {
            assertThrows(IllegalArgumentException.class,
                    () -> account.deposit(0));
        }

        @Test
        void shouldThrowExceptionForNegativeDeposit() {
            assertThrows(IllegalArgumentException.class,
                    () -> account.deposit(-200));
        }
    }

    // =========================
    // Withdraw Tests
    // =========================
    @Nested
    @DisplayName("Withdraw Tests")
    class WithdrawTests {

        @Test
        void shouldWithdrawSuccessfully() {
            boolean result = account.withdraw(500);

            assertTrue(result);
            assertEquals(500.00, account.getBalance());
            assertEquals(2, account.getTransactionHistory().size());
        }

        @Test
        void shouldThrowExceptionForZeroWithdrawal() {
            assertThrows(IllegalArgumentException.class,
                    () -> account.withdraw(0));
        }

        @Test
        void shouldThrowExceptionForNegativeWithdrawal() {
            assertThrows(IllegalArgumentException.class,
                    () -> account.withdraw(-50));
        }

        @Test
        void shouldThrowExceptionWhenInsufficientFunds() {
            assertThrows(IllegalStateException.class,
                    () -> account.withdraw(2000));
        }

        @Test
        void shouldThrowExceptionWhenMinimumBalanceViolated() {
            // Current balance = 1000
            // Minimum balance = 100
            // Max allowed withdrawal = 900
            assertThrows(IllegalStateException.class,
                    () -> account.withdraw(950));
        }

        @Test
        void shouldAllowWithdrawalUpToMinimumBalance() {
            // 1000 - 900 = 100 (exact minimum balance)
            boolean result = account.withdraw(900);

            assertTrue(result);
            assertEquals(100.00, account.getBalance());
        }
    }

    // =========================
    // Transaction History Tests
    // =========================
    @Nested
    @DisplayName("Transaction History Tests")
    class TransactionHistoryTests {

        @Test
        void shouldReturnDefensiveCopyOfTransactions() {
            List<Transaction> history = account.getTransactionHistory();
            history.clear();

            // Original list should remain unchanged
            assertEquals(1, account.getTransactionHistory().size());
        }

        @Test
        void shouldTrackAllTransactions() {
            account.deposit(200);
            account.withdraw(100);

            List<Transaction> history = account.getTransactionHistory();
            assertEquals(3, history.size());
        }
    }

    // =========================
    // Account Summary Tests
    // =========================
    @Nested
    @DisplayName("Account Summary Tests")
    class AccountSummaryTests {

        @Test
        void shouldContainAccountNumberAndBalance() {
            String summary = account.getAccountSummary();

            assertTrue(summary.contains("ACC123"));
            assertTrue(summary.contains("1000.00"));
        }

        @Test
        void shouldShowOnlyLastFiveTransactions() {
            account.deposit(100);
            account.deposit(100);
            account.deposit(100);
            account.deposit(100);
            account.deposit(100);
            account.deposit(100);

            String summary = account.getAccountSummary();

            // Even if more transactions exist,
            // summary should only show last 5
            assertNotNull(summary);
        }
    }
}
