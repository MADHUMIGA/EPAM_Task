package com.epam.campus;

// ConcreteComponent
public class Espresso implements Coffee {
    @Override
    public String getDescription() {
        return "Espresso";
    }

    @Override
    public double cost() {
        return 3.0;
    }
}