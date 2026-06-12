package com.epam.campus;

public class Latte implements Coffee {
    @Override
    public String getDescription() {
        return "Latte";
    }

    @Override
    public double cost() {
        return 4.0;
    }
}