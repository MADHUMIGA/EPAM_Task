package com.epam.campus;

import java.util.*;

public class ProductService {
    private final Set<Product> products = new TreeSet<>((p1,p2)-> Double.compare(p1.getProductPrice(),p2.getProductPrice()));

    void addProduct(Product product){
        products.add(product);
    }

    public void printPrices() {
        products.forEach(System.out::println);
    }

}
