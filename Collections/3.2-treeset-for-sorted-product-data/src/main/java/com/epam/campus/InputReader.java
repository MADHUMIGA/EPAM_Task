package com.epam.campus;

import java.util.Scanner;

public class InputReader {
    Scanner sc = new Scanner(System.in);

    /**
     * Validates Product count
     * @return count if valid else throw exception
     */
    public int readProductCount() {
        while (true) {
            try {
                System.out.println("Enter number of Products: ");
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
     * reads Product details
     * @return Product object
     */
    public Product readProduct() {

        String name;
        while (true) {
            try {
                System.out.print("Enter Product name: ");
                name = ProductValidator.validateName(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        double price;
        while(true){
            try{
                System.out.println("Enter Product price: ");
                price = ProductValidator.validatePrice(Double.parseDouble(sc.nextLine()));
                break;
            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        return new Product(name,price);
    }
}
