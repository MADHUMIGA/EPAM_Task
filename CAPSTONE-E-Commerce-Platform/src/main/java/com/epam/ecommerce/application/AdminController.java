package com.epam.ecommerce.application;

import com.epam.ecommerce.product.service.ProductService;
import com.epam.ecommerce.ui.ProductReader;
import com.epam.ecommerce.user.model.User;

import java.util.Scanner;

public class AdminController implements Controller{
    final Scanner scanner=new Scanner(System.in);
    final ProductService productService=new ProductService();
    final ProductReader productReader=new ProductReader(scanner,productService);
    final ProductPrinter productPrinter=new ProductPrinter();

    @Override
    public void handleUserSession(User user) {
        while (true) {
            System.out.println("\nAdmin Dashboard");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Remove Product");
            System.out.println("4. View Products");
            System.out.println("5. Logout");

            String input = scanner.nextLine();

            if (!input.matches("\\d+")) {
                System.out.println("Please enter a valid number(1/2/3)");
                continue;
            }

            int choice = Integer.parseInt(input);

            switch (choice) {

                case 1 -> {
                   productReader.readProduct();
                   System.out.println("Product added successfully!");
                }
                case 2 -> { // update product
                    try {
                        System.out.print("Enter Product ID: ");
                        int id = scanner.nextInt();

                        System.out.print("Enter new name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter new category: ");
                        String category = scanner.nextLine();

                        System.out.print("Enter new stock: ");
                        double price = scanner.nextDouble();

                        System.out.print("Enter new price: ");
                        int stock = scanner.nextInt();

                        productService.updateProduct(id, name, category, price, stock);

                        System.out.println("Product updated successfully!");

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 3 -> {
                    try {
                        int id = productReader.readProductId();
                        productService.removeProductById(id);
                        System.out.println("Product removed successfully!");
                    }
                    catch(Exception e){
                        System.out.println(e.getMessage());
                    }
                }

                case 4 -> {
                    productPrinter.printProducts(productService.getProducts());
                }

                case 5 -> {
                    return;
                }

                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
