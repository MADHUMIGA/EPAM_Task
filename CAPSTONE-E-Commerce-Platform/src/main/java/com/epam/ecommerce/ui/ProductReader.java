package com.epam.ecommerce.ui;

import com.epam.ecommerce.product.service.ProductService;

import java.util.Scanner;

public class ProductReader {
    private final Scanner scanner;
    private final ProductService productService;

    public ProductReader(Scanner scanner, ProductService productService) {
        this.scanner = scanner;
        this.productService = productService;
    }

    public void readProduct(){

        try {
            String category= readValidCategory();
            String name = readValidName();
            double price= readValidPrice();
            long stock= readValidStock();

            productService.addProduct(name, price, category, stock);
        }
        catch(Exception e){
            System.out.println(e.getMessage());

        }

    }


    private String readValidName(){
        while(true){
            System.out.println("Enter Product Name:");
            String name = scanner.nextLine();

            if(name.trim().isEmpty()){
                System.out.println("Name cannot be empty!!");
            }
            else{
                return name;
            }

        }
    }

    private double readValidPrice(){
        while(true){
            System.out.println("Enter Product Price:");

            try{
                return Double.parseDouble(scanner.nextLine());
            }
            catch(NumberFormatException e){
                System.out.println("Invalid number format!!");
            }
        }
    }

    private String readValidCategory(){
        while(true){
            System.out.println("Enter Product Category:");
            String name = scanner.nextLine();

            if(name.trim().isEmpty()){
                System.out.println("Category cannot be empty!!");
            }
            else{
                return name;
            }

        }
    }

    private long readValidStock(){
        while(true){
            System.out.println("Enter Product Stock:");

            try{
                return Long.parseLong(scanner.nextLine());
            }
            catch(NumberFormatException e){
                System.out.println("Invalid number format!!");
            }
        }
    }

    public int readProductId(){
        while(true){
            System.out.println("Enter Product Id:");

            try{
                return Integer.parseInt(scanner.nextLine());
            }
            catch(NumberFormatException e){
                System.out.println("Invalid number format!!");
            }
        }
    }

}
