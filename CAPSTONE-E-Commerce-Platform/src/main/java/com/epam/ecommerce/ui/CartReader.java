package com.epam.ecommerce.ui;

import com.epam.ecommerce.cart.service.CartService;
import com.epam.ecommerce.product.service.ProductService;

import java.util.Scanner;

public class CartReader {

    private final Scanner scanner;

    public CartReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public int readProductId() {
        while (true) {
            System.out.println("Enter Product Id:");
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format!!");
            }
        }
    }

    public int readQuantity() {
        while (true) {
            System.out.println("Enter Quantity:");
            try {
                int qty = Integer.parseInt(scanner.nextLine());
                if (qty <= 0) {
                    System.out.println("Quantity must be greater than zero.");
                    continue;
                }
                return qty;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format!!");
            }
        }
    }
}
