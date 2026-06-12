package com.epam.campus;

/**
 * A service interface for performing division operations.
 */
public interface DivisionService {

    /**
     * Divides two integers and returns the quotient.
     *
     * @param dividend  the numerator
     * @param divisor the denominator
     * @return the result of division
     * @throws ArithmeticException if division by zero occurs
     */
    int divide(int dividend, int divisor) throws ArithmeticException;
}
