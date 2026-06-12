package com.epam.campus;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("DiscountCalculator Comprehensive Test Suite")
class DiscountCalculatorTest {

    private DiscountCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new DiscountCalculator();
    }

    // ======================================
    // NEGATIVE & INVALID INPUT TESTS
    // ======================================

    @Test
    void shouldThrowException_WhenPurchaseAmountIsNegative() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateDiscount("REGULAR", -100));
    }

    @Test
    void shouldThrowException_WhenCustomerTypeIsInvalid() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateDiscount("GOLD", 1000));
    }

    // ======================================
    // REGULAR CUSTOMER TESTS
    // ======================================

    @Test
    void regular_ShouldNotGetDiscount_BelowMinimum() {
        double result = calculator.calculateDiscount("REGULAR", 999.99);
        assertEquals(999.99, result, 0.0001);
    }

    @Test
    void regular_ShouldGetDiscount_AtMinimum() {
        double result = calculator.calculateDiscount("REGULAR", 1000);
        assertEquals(950.0, result, 0.0001); // 5% discount
    }

    @Test
    void regular_ShouldGetBulkDiscount_WhenAbove5000() {
        double result = calculator.calculateDiscount("REGULAR", 5000);
        // 5% regular + 5% bulk = 10%
        assertEquals(4500.0, result, 0.0001);
    }

    // ======================================
    // PREMIUM CUSTOMER TESTS
    // ======================================

    @Test
    void premium_ShouldAlwaysGet10Percent() {
        double result = calculator.calculateDiscount("PREMIUM", 1000);
        assertEquals(900.0, result, 0.0001);
    }

    @Test
    void premium_ShouldGetBulkExtra_WhenAbove5000() {
        double result = calculator.calculateDiscount("PREMIUM", 5000);
        // 10% + 5% = 15%
        assertEquals(4250.0, result, 0.0001);
    }

    // ======================================
    // VIP CUSTOMER TESTS
    // ======================================

    @Test
    void vip_ShouldAlwaysGet15Percent() {
        double result = calculator.calculateDiscount("VIP", 1000);
        assertEquals(850.0, result, 0.0001);
    }

    @Test
    void vip_ShouldGetBulkExtra_WhenAbove5000() {
        double result = calculator.calculateDiscount("VIP", 5000);
        // 15% + 5% = 20%
        assertEquals(4000.0, result, 0.0001);
    }

    // ======================================
    // BOUNDARY TESTS
    // ======================================

    @Test
    void shouldApplyBulkDiscount_ExactlyAt5000() {
        double result = calculator.calculateDiscount("PREMIUM", 5000);
        assertEquals(4250.0, result, 0.0001);
    }

    @Test
    void shouldNotApplyBulkDiscount_JustBelow5000() {
        double result = calculator.calculateDiscount("PREMIUM", 4999.99);
        assertEquals(4499.991, result, 0.001);
    }

    // ======================================
    // CASE INSENSITIVITY TEST
    // ======================================

    @Test
    void shouldAcceptLowerCaseCustomerType() {
        double result = calculator.calculateDiscount("vip", 1000);
        assertEquals(850.0, result, 0.0001);
    }

    // ======================================
    // getDiscountDetails TEST
    // ======================================

    @Test
    void shouldReturnFormattedDiscountDetails() {

        String details = calculator.getDiscountDetails("VIP", 1000);

        assertTrue(details.contains("Customer Type: VIP"));
        assertTrue(details.contains("Purchase Amount: $1000.00"));
        assertTrue(details.contains("Final Price: $850.00"));
        assertTrue(details.contains("You Saved: $150.00 (15.0%)"));
    }
}
