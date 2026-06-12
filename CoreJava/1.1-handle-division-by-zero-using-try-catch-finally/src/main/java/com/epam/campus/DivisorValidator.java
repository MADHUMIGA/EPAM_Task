package com.epam.campus;

public class DivisorValidator implements DivisionService{

    private static final String INVALID_DIVISION_MSG = "Dividend should not be zero.";
    private static final String OVERFLOW_DIVISION_MSG = "Integer Overflow. Enter Integer within range";

    /**
     * Basic integer division implementation of DivisionService.
     */
    public int divide(int dividend,int divisor){
        if(divisor==0){
            throw new ArithmeticException(INVALID_DIVISION_MSG);
        }
        long result = (long) dividend / divisor;

        if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
            throw new ArithmeticException(OVERFLOW_DIVISION_MSG);
        }

        return (int) result;

    }

}
