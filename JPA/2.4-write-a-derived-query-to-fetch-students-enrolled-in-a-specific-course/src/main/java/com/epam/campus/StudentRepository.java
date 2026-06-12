package com.epam.campus;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Long> {

    /**
     * Finds all students enrolled in a course with the given name.
     *
     * @param title the name of the course
     * @return list of students
     */
    List<Student> findByCoursesTitle(String title);
}
