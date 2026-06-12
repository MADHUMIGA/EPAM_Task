package com.epam.campus;

/**
 * TreeMap to store student IDs as keys and their names as values
 */
public class App {
    public static void main(String[] args) {
        InputReader inputReader=new InputReader();
        StudentService studentService =new StudentService();

        //input logic
        int count = inputReader.readStudentCount();
        for(int i=0;i<count;i++){
            studentService.addStudent(inputReader.readStudent());
        }

        //output logic
        studentService.getStudent();
    }
}
