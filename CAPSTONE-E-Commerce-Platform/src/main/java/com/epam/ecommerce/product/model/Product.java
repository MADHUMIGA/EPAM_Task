package com.epam.ecommerce.product.model;

public class Product {
    private final int productId;
    private String productName;
    private double productPrice;
    private String productCategory;
    private long productStock;

    public Product(int productId, String productName, double productPrice,String productCategory, long productStock) {
        this.productId=productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productCategory=productCategory;
        this.productStock= productStock;

    }

    public void setProductStock(long productStock) {
        this.productStock = productStock;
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

    public long getProductStock() {
        return productStock;
    }

    public void setProductName(String name){
        this.productName=name;
    }

    public void setProductCategory(String category){
        this.productCategory=category;
    }

    public void setProductPrice(double price){
        this.productPrice=price;
    }


    public String getProductCategory() {
        return productCategory;
    }

}
