package com.epam.campus;
import java.util.List;

/**
 * program that uses Streams' flatMap() to flatten a list of lists of integers into a single list
 * and print the result.
 */


public class App {

    public static void main(String[] args) {

        NestedListReader reader = new NestedListReader();
        FlatListService service = new FlatListService();
        ListPrinter printer = new ListPrinter();

        // Read nested list from user
        List<List<Integer>> nested = reader.readNestedList();

        // Flatten
        List<Integer> flat = service.flattenNestedList(nested);

        // Print
        printer.printList(flat);
    }
}
