package com.epam.campus;



/**
 * Product Inventory Management
 */
public class Product {

     private int productId;
     private String productName;
     private int price;


    public Product(int productId, String productName, int price) {

        validateProductId(productId);
        validateProductName(productName);
        validatePrice(price);

        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    private void validatePrice(int price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
    }

    private void validateProductName(String productName) {
        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be null or empty.");
        }
    }

    private void validateProductId(int productId) {
        if(productId<=0){
            throw new IllegalArgumentException("Product ID must be greater than zero.");
        }
    }

    //GETTER
    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public int getPrice() {
        return price;
    }

    //SETTER
    public void setProductId(int productId) {
        this.productId = productId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setPrice(int price) {
        this.price = price;
    }


    public void display(){
        System.out.println(this);
    }

    public String toString(){
        return "Product Details:\n" +
                "Product ID: " + productId + "\n" +
                "Product Name: " + productName + "\n" +
                "Price: " + price;
    }
    public static void main(String[] args) {
        Product product=new Product(6,"Keyboard",1000);
        product.display();
    }
}
