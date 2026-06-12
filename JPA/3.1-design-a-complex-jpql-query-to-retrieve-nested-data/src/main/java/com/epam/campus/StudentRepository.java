package com.epam.campus;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Long> {

    /**
     * Fetch students along with the names of courses they are enrolled in.
     * returns DTO
     */
    @Query("SELECT new com.epam.campus.StudentCourseDTO(s.name, c.title) FROM Student s JOIN s.courses c")
    List<StudentCourseDTO> findStudentsWithCourseName();
}
