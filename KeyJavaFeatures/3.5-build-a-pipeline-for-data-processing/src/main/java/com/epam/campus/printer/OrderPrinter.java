package com.epam.campus.printer;

import java.util.List;

public class OrderPrinter {

    /**
     * Prints the processed order IDs.
     *
     * @param orderIds List of order IDs
     */
    public void printOrders(List<String> orderIds) {
        if (orderIds == null || orderIds.isEmpty()) {
            System.out.println("No valid orders to display.");
            return;
        }

        System.out.println("\nProcessed Order IDs:");
        orderIds.forEach(System.out::println);
    }
}
