package com.epam.campus;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Rectangle extends Shape {
    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Rectangle with width " + width + " and height " + height);
    }

    @Override
    public double getArea() {
        double area = width * height;
        BigDecimal bd = new BigDecimal(area).setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }
}
