package com.epam.campus.reader;

import com.epam.campus.model.Order;
import com.epam.campus.validator.OrderValidator;

import java.util.*;
public class OrderReader {

    private final Scanner sc = new Scanner(System.in);

    /**
     * Reads orders from the user.
     *
     * @return List of orders
     */
    public List<Order> readOrders() {
        List<Order> orders = new ArrayList<>();

        System.out.print("How many orders do you want to enter? ");
        int count = readInt();

        for (int i = 1; i <= count; i++) {
            System.out.print("Enter Order ID for order " + i + ": ");
            String orderId = sc.nextLine().trim();

            boolean isCancelled = false;
            while (true) {
                System.out.print("Is order " + i + " cancelled? (true/false): ");
                String cancelledInput = sc.nextLine().trim();
                if ("true".equalsIgnoreCase(cancelledInput)) {
                    isCancelled = true;
                    break;
                } else if ("false".equalsIgnoreCase(cancelledInput)) {
                    isCancelled = false;
                    break;
                } else {
                    System.out.println("Invalid input. Please enter true or false.");
                }
            }

            Order order = new Order(orderId, isCancelled);
            try {
                OrderValidator.validateOrder(order);
                orders.add(order);
            } catch (IllegalArgumentException e) {
                System.out.println("Skipping order: " + e.getMessage());
            }
        }

        return orders;
    }

    private int readInt() {
        while (true) {
            String input = sc.nextLine().trim();
            try {
                int val = Integer.parseInt(input);
                if (val <= 0) {
                    System.out.println("Enter a positive number.");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }
}