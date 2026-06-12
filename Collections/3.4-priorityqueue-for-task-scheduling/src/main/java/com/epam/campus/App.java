package com.epam.campus;

import java.util.*;

/**
 * PriorityQueue to manage tasks with different priorities
 */
public class App {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        TaskService taskService = new TaskService();
        TaskReader taskReader = new TaskReader();

        System.out.println("To-do-List \uD83C\uDFAF ");

        while(true) {
            int option = taskReader.readOption();
            if (option == 1) {
                Task task = taskReader.readTask();
                taskService.addTask(task);
            } else if (option == 2) {
                System.out.print("Enter Task ID: ");
                int id=sc.nextInt();
                if(taskService.removeTask(id)){
                    System.out.println("Task "+id+" removed!");
                }
                else{
                    System.out.println("Invalid Task ID");
                }
            } else if (option == 3) {
                taskService.printTask();
            } else if (option == 4) {
                break;
            }
        }

        sc.close();
    }
}
