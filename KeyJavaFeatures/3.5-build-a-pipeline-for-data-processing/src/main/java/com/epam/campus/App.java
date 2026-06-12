package com.epam.campus;

import com.epam.campus.model.Order;
import com.epam.campus.printer.OrderPrinter;
import com.epam.campus.reader.OrderReader;
import com.epam.campus.service.OrderProcessor;

import java.util.List;

public class App {
    public static void main(String[] args) {

        OrderReader reader = new OrderReader();
        OrderProcessor processor = new OrderProcessor();
        OrderPrinter printer = new OrderPrinter();

        List<Order> orders = reader.readOrders();       // Read input
        List<String> processed = processor.processOrders(orders); // Process pipeline
        printer.printOrders(processed);                 // Print results
    }
}
