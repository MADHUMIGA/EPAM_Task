package com.epam.campus;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Triangle extends Shape {
    private final double base;
    private final double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Triangle with base " + base + " and height " + height);
    }

    @Override
    public double getArea() {

        double area = 0.5 * base * height;
        BigDecimal bd = new BigDecimal(area).setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }
}