package com.epam.campus;

import java.util.*;

public class ProductService {
    List<Product> products=new ArrayList<>();

    /**
     * adds product to list
     * @param product new product
     */
    void addProduct(Product product){
        products.add(product);
    }


    /**
     * spliterator divides product into parts
     */
    void getProduct(){
        Spliterator<Product> sp1 = products.spliterator();
        Spliterator<Product> sp2 = sp1.trySplit();
        Spliterator<Product> sp3 = sp2!=null?sp2.trySplit():null;

        System.out.println("Product Details");

        System.out.println("Part 1:");
        sp1.forEachRemaining(this::printProduct);

        if(sp2!=null){
        System.out.println("Part 2:");
        sp2.forEachRemaining(this::printProduct);
        }

        if(sp3!=null) {
            System.out.println("Part 3:");
            sp3.forEachRemaining(this::printProduct);
        }
    }

    /**
     * prints the product
     * @param p product object
     */
    void printProduct(Product p){
            System.out.println("[ Product_Id: "+p.getId()+" | Product_Name: "+p.getName()+" | Product_Price: "+p.getPrice()+" ]");
    }
}
