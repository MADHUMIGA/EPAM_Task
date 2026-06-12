package com.epam.campus;

import java.util.*;

public class StudentService {

    Map<String,Grade> students=new HashMap<>();

    /**
     * Adds Student to queue
     * @param student new Student object
     */
    public void addStudent(Student student){
        students.put(student.getName(),student.getGrade());
    }

    /**
     * Prints Student in queue
     */
    public void print(){
        System.out.println("Student Details: ");
        int i = 1;
        for(Map.Entry<String,Grade> entry: students.entrySet()){
            System.out.println("Student "+(i++)+"[Student_Id :"+entry.getKey()+"| Student_Name :"+entry.getValue()+" ]");
        }
    }
    

}
