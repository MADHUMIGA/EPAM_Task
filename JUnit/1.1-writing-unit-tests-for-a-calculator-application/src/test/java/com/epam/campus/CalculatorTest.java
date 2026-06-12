package com.epam.campus;


import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for Calculator App.
 */


@DisplayName("Calculator Test Suite")
public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // ===================== ADD TESTS =====================

    @Nested
    @DisplayName("Addition Tests")
    class AddTests {

        @Test
        @DisplayName("Add two positive numbers")
        void add_PositiveNumbers() {
            assertEquals(5, calculator.add(2, 3), 0.0001);
        }

        @Test
        @DisplayName("Add two negative numbers")
        void add_NegativeNumbers() {
            assertEquals(-5, calculator.add(-2, -3), 0.0001);
        }

        @Test
        @DisplayName("Add number with zero")
        void add_WithZero() {
            assertEquals(5, calculator.add(5, 0), 0.0001);
        }

        @Test
        @DisplayName("Add decimal numbers")
        void add_Decimals() {
            assertEquals(5.5, calculator.add(2.2, 3.3), 0.0001);
        }

        @Test
        @DisplayName("Add large numbers (boundary test)")
        void add_LargeNumbers() {
            assertEquals(Double.MAX_VALUE,
                    calculator.add(Double.MAX_VALUE, 0),
                    0.0001);
        }
    }

    // ===================== SUBTRACT TESTS =====================

    @Nested
    @DisplayName("Subtraction Tests")
    class SubtractTests {

        @Test
        void subtract_PositiveNumbers() {
            assertEquals(1, calculator.subtract(3, 2), 0.0001);
        }

        @Test
        void subtract_NegativeNumbers() {
            assertEquals(-1, calculator.subtract(-3, -2), 0.0001);
        }

        @Test
        void subtract_WithZero() {
            assertEquals(5, calculator.subtract(5, 0), 0.0001);
        }
    }

    // ===================== MULTIPLY TESTS =====================

    @Nested
    @DisplayName("Multiplication Tests")
    class MultiplyTests {

        @Test
        void multiply_PositiveNumbers() {
            assertEquals(6, calculator.multiply(2, 3), 0.0001);
        }

        @Test
        void multiply_WithZero() {
            assertEquals(0, calculator.multiply(5, 0), 0.0001);
        }

        @Test
        void multiply_NegativeNumbers() {
            assertEquals(-10, calculator.multiply(-2, 5), 0.0001);
        }
    }

    // ===================== DIVIDE TESTS =====================

    @Nested
    @DisplayName("Division Tests")
    class DivideTests {

        @Test
        void divide_PositiveNumbers() {
            assertEquals(2, calculator.divide(10, 5), 0.0001);
        }

        @Test
        void divide_NegativeNumbers() {
            assertEquals(-2, calculator.divide(-10, 5), 0.0001);
        }

        @Test
        void divide_ByVerySmallNumber() {
            assertEquals(1000000,
                    calculator.divide(1, 0.000001),
                    0.1); // relaxed delta due to large result
        }

        @Test
        @DisplayName("Divide by zero should throw ArithmeticException")
        void divide_ByZero_ShouldThrowException() {

            ArithmeticException exception =
                    assertThrows(ArithmeticException.class,
                            () -> calculator.divide(5, 0));

            assertEquals("Division by zero is not allowed", exception.getMessage());
        }
    }
}



