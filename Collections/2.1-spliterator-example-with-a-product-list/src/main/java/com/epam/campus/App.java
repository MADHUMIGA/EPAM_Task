package com.epam.campus;

/**
 * Use a Spliterator to divide the list into multiple parts and process each part separately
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

        //output logic
        productService.getProduct();


    }
}
