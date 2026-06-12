package com.epam.campus;

import java.util.*;

public class ReadCustomer {
    Scanner sc=new Scanner(System.in);

    /**
     * Validates ticket count
     * @return count if valid else throw exception
     */
    public int readCustomerCount(){
        while(true){
            try{
                System.out.println("Enter number of Tickets: ");
                int count = sc.nextInt();
                if (count <= 0) {
                    throw new IllegalArgumentException("Count should be greater than or equal to 1");
                }
                sc.nextLine();     //clear new line
                return count;
            } catch (Exception e) {
                System.out.println("Invalid count. Try again.");
                sc.nextLine();     //consume invalid input
            }

        }

    }

    /**
     * reads customer details
     * @return Customer object
     */
    public Customer readCustomer() {

        String name;
        while (true) {
            try {
                System.out.print("Enter customer name: ");
                name = CustomerValidator.validateName(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        String issue;
        while (true) {
            try {
                System.out.print("Enter issue: ");
                issue = CustomerValidator.validateIssue(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        Priority priority;
        while (true) {
            try {
                System.out.println("Select Priority:");
                System.out.println("1-> HIGH");
                System.out.println("2-> MEDIUM");
                System.out.println("3-> LOW");
                System.out.print("Enter choice 1/2/3: ");

                priority = CustomerValidator.validatePriority(sc.nextInt());
                sc.nextLine();
                break;
            } catch (Exception e) {
                System.out.println("Invalid Priority! Select Valid Priority Number.");
                sc.nextLine();
            }
        }

        return new Customer(name, issue, priority);
    }


}
