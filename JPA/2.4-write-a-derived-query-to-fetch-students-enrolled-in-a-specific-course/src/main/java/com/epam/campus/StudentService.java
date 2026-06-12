package com.epam.campus;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
 private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    List<Student> getStudentsByCourseName(String title){
        return studentRepository.findByCoursesTitle(title);
    }
}
