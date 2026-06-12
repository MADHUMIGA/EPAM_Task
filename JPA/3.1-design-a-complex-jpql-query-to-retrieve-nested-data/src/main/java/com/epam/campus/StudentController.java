package com.epam.campus;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * GET /api/students/courses/dto
     * Returns a list of students with the names of courses they are enrolled in (DTO version)
     */
    @GetMapping("/courses/dto")
    public List<StudentCourseDTO> getStudentsWithCoursesDTO() {
        return studentService.getAllStudentsWithCoursesEnrolled();
    }


}