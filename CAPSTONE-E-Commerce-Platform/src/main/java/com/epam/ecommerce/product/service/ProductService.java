package com.epam.ecommerce.product.service;

import com.epam.ecommerce.product.model.Product;

import java.util.*;

public class ProductService {

    private final Map<Integer,Product> products=new HashMap<>();
    private int idCounter=1;

    public ProductService() {
        seedProducts();
    }

    private void seedProducts() {
        addProduct("Phone", 25000,"Electronics",100);
        addProduct("Headphones", 3000,"Electronics",230);
        addProduct("Pen", 20,"Stationery",420);
        addProduct("Nike", 4000,"shoe",40);

    }


    // ---------------- CRUD ----------------
    public void addProduct(String name,double price,String category, long stock){
        if(name==null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Product name cannot be empty");
        }

        if(price<=0){
            throw new IllegalArgumentException("Price must be positive");
        }

        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }

        if(isDuplicate(name)) {
            throw new IllegalArgumentException("Product with same name already exists");
        }

        int currentId = idCounter++;
        Product product = new Product(currentId, name.trim(), price,category, stock);
        products.put(currentId, product);
    }


    private boolean isDuplicate(String name){
        return products.values().stream()
                .anyMatch(p->p.getProductName().equalsIgnoreCase(name.trim()));
    }


    public void removeProductById(int id){
       boolean removed= products.values().removeIf(p->p.getProductId()==id);
       if(!removed){
           throw new IllegalArgumentException("Product not found");
       }

    }

    public void updateProduct(int id, String name, String category,
                              double price, int stock) {

        Product existing = products.get(id);

        if (existing == null) {
            throw new IllegalArgumentException("Product not found");
        }

        // Check duplicate name (excluding same product)
        boolean duplicate = products.values().stream()
                .anyMatch(p -> p.getProductId() != id &&
                        p.getProductName().equalsIgnoreCase(name.trim()));

        if (duplicate) {
            throw new IllegalArgumentException("Product name already exists");
        }

        existing.setProductName(name.trim());
        existing.setProductCategory(category.trim());
        existing.setProductPrice(price);
        existing.setProductStock(stock);
    }

    // ---------------- RETRIEVAL ----------------
    public Product getProductById(int id){
       Product product=products.get(id);
       if(product==null){
           throw new IllegalArgumentException("Product not found");
       }
       return product;
    }


    public List<Product> getProducts(){
        return List.copyOf(products.values());
    }

    // ---------------- SEARCH ----------------

    public List<Product> searchByName(String name){
        if (name == null || name.isBlank()) {
            return List.of();
        }
        return products.values().stream()
                .filter(p->p.getProductName()
                        .toLowerCase()
                        .contains(name.toLowerCase()))
                .toList();

    }

    public List<Product> searchByCategory(String category){
        if (category == null || category.isBlank()) {
            return List.of();
        }
        return products.values().stream()
                .filter(p->p.getProductCategory()
                        .toLowerCase()
                        .contains(category.toLowerCase()))
                .toList();

    }

    public List<Product> searchByPriceRange(double min,double max){
        if (min < 0 || max < 0 || min > max) {
            throw new IllegalArgumentException("Invalid price range");
        }
        return products.values().stream()
                .filter(p->p.getProductPrice()>=min &&
                                   p.getProductPrice()<=max)
                .toList();

    }

}
