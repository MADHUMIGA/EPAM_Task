package com.epam.campus;

public class Product {
    private static int count=1;
    private final int id;
    private final String name;
    private final double price;

    public Product(String name, double price) {
        this.id = count++;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }


}
