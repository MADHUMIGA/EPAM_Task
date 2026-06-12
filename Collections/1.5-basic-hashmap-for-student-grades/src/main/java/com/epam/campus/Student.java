package com.epam.campus;

public class Student {
    private static int count=1;
    private final int id;
    private final String name;
    private final Grade grade;

    public Student(String name, Grade grade) {
        this.id = count++;
        this.name = name;
        this.grade = grade;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Grade getGrade() {
        return grade;
    }

    @Override
    public String toString(){
        return "[Student_Id: "+id+" Student_Name: "+name+" Student_grade: "+grade+"]";
    }
}
