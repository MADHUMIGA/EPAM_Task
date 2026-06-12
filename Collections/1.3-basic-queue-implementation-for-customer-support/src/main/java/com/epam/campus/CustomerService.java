package com.epam.campus;

import java.util.*;

public class CustomerService {
    PriorityQueue<Customer> queue = new PriorityQueue<>((
            c1,c2)->(c1.getPriority()).compareTo(c2.getPriority()));



    /**
     * Adds customer to queue
     * @param customer new customer object
     */
    public void addCustomer(Customer customer){
        queue.add(customer);
    }

    /**
     * Prints customer in queue
     */
    public void print(){
        System.out.println("Customer Details in Priority Order: ");
        int i = 1;
        while (!queue.isEmpty()) {
            System.out.println("Customer " + i++ + " " + queue.poll());
        }
    }

}
