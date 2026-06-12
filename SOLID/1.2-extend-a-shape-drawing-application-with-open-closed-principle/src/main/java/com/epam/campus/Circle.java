package com.epam.campus;

import java.math.*;

public class Circle extends Shape {
    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Circle with radius " + radius);
    }

    @Override
    public double getArea() {
        double area = Math.PI * radius * radius;
        BigDecimal bd = new BigDecimal(area).setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }
}
