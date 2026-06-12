package com.epam.ecommerce.application;

import com.epam.ecommerce.order.model.Order;
import com.epam.ecommerce.order.model.OrderItem;
import com.epam.ecommerce.product.model.Product;

import java.util.Collection;

public class ProductPrinter {

    public void printProducts(Collection<Product> products) {

        if (products == null || products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        System.out.println("=========== Available Products ===========");

        System.out.printf("%-10s %-20s %-15s %-12s %-8s%n",
                "ID", "Name", "Category", "Price", "Stock");

        System.out.println("--------------------------------------------------------------------------");

        for (Product product : products) {
            System.out.printf("%-10s %-20s %-15s ₹%-11.2f %-10s%n",
                    product.getProductId(),
                    product.getProductName(),
                    product.getProductCategory(),
                    product.getProductPrice(),
                    product.getProductStock());

        }

        System.out.println("--------------------------------------------------------------------------");
    }

    public void printOrders(Collection<Order> orders) {

        if (orders == null || orders.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }

        System.out.println("=========== Orders ===========");

        for (Order order : orders) {

            System.out.println("\nOrder ID: " + order.getId());
            System.out.println("Customer: " + order.getUser().getName());


            System.out.printf("%-11s %-12s %-12s %-10s%n",
                    "Product", "Price", "Quantity", "Subtotal");

            System.out.println("----------------------------------------------------------");

            for (OrderItem item : order.getItems()) {

                System.out.printf("%-10s %-11.2f ₹%-11d %-11.2f%n",
                        item.getProductName(),
                        item.getPriceAtPurchase(),
                        item.getQuantity(),
                        item.getSubtotal());

            }

            System.out.println("----------------------------------------------------------");
            System.out.printf("Total Amount: ₹%.2f%n", order.getTotalAmount());
            System.out.println("====================================================");
        }
    }
}


