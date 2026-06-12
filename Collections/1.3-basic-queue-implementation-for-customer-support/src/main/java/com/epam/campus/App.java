package com.epam.campus;

import java.util.*;

/**
 * PriorityQueue to simulate a customer support system
 */
public class App {
    public static void main(String[] args) {

     ReadCustomer readCustomer=new ReadCustomer();
     CustomerService customerService =new CustomerService();

     //input logic
     int count = readCustomer.readCustomerCount();
     for(int i=0;i<count;i++){
         customerService.addCustomer(readCustomer.readCustomer());
     }

     //output logic
     customerService.print();


    }
}
