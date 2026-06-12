package com.epam.campus;

import java.util.Map;
import java.util.*;

public class StudentService {
    Map<Integer,String> students=new TreeMap<>();

    /**
     * adds student to map
     * @param student new object
     */
    void addStudent(Student student){
        students.put(student.getId(),student.getName());
    }

    /**
     * prints student key and value
     */
    void getStudent(){
        for(Map.Entry<Integer,String> entry: students.entrySet()){
            System.out.println("Student_Id: "+entry.getKey()+" | Student_Name: "+entry.getValue());
        }
    }
}
