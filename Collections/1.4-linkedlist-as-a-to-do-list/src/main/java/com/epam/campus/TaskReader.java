package com.epam.campus;

import java.time.*;
import java.time.format.*;
import java.util.*;

public class TaskReader {
    Scanner sc=new Scanner(System.in);

    /**
     * reads option
     * @return option selected
     */
    public int readOption(){
        while(true) {
            System.out.println("Options:");
            System.out.println("1.Create Task");
            System.out.println("2.Remove Task");
            System.out.println("3.View Task");
            System.out.println("4.Exit");
            System.out.println("Select 1/2/3/4: ");

            try {
                int option = sc.nextInt();
                if(option<=0 || option>4){
                    throw new IllegalArgumentException();
                }
                sc.nextLine();
                return option;
            }
            catch(Exception e){
                System.out.println("Invalid Option Selected!");
                sc.nextLine();
            }

        }
    }

    /**
     * reads task details
     * @return Task object
     */
    public Task readTask(){

        String name;
        while (true) {
            try {
                System.out.print("Enter Task name: ");
                name = InputValidator.validateName(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        String description;
        while (true) {
            try {
                System.out.print("Enter description: ");
                description = InputValidator.validateDescription(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        LocalDate date;
        while (true) {
            try {
                System.out.print("Enter due date (yyyy-MM-dd): ");
                date = InputValidator.validateDate(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        return new Task(name,description,date);
    }
}
