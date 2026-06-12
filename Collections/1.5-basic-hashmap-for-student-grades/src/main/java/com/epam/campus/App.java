package com.epam.campus;

/**
 * HashMap to store student names as keys and their grades as values.
 */
public class App {
    public static void main(String[] args) {

        InputReader inputReader=new InputReader();
        StudentService StudentService =new StudentService();

        //input logic
        int count = inputReader.readStudentCount();
        for(int i=0;i<count;i++){
            StudentService.addStudent(inputReader.readStudent());
        }

        //output logic
        StudentService.print();
    }
}
