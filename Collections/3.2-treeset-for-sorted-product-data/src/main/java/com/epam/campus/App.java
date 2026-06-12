package com.epam.campus;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        InputReader inputReader=new InputReader();
        ProductService productService=new ProductService();

        //input logic
        int count = inputReader.readProductCount();
        for(int i=0;i<count;i++) {
            productService.addProduct(inputReader.readProduct());
        }

        System.out.println("\nProducts sorted by price:");
        productService.printPrices();
    }

}
