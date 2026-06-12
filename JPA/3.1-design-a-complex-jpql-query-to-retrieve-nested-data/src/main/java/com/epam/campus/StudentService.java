package com.epam.campus;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class StudentService {

 private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    List<StudentCourseDTO> getAllStudentsWithCoursesEnrolled(){

        return studentRepository.findStudentsWithCourseName();
    }
}
