package com.epam.campus.service;

import org.springframework.stereotype.Component;

@Component
public class CalculatorService {
    public long addition(long num1,long num2){
        return num1+num2;
    }
    public long subtraction(long num1,long num2){
        return num1-num2;
    }
    public long multiplication(long num1,long num2){
        return num1*num2;
    }
    public double division(long num1,long num2){
        if(num2==0) throw new ArithmeticException("Denominator should not be zero.");
        return (double)num1/num2;
    }

}
