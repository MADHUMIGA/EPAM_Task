package com.epam.campus;

public class Product {
    private static int count=1;
    private final int productId;
    private final String productName;
    private final double productPrice;

    public Product(String productName, double productPrice) {
        this.productId = count++;
        this.productName = productName;
        this.productPrice = productPrice;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    @Override
    public String toString(){
        return "[ Product_Name: "+getProductName()+" | Product_Price: "+getProductPrice()+" ]";
    }
}
