package com.learn.project.md3_ss4.repositories;

import com.learn.project.md3_ss4.entities.CourseStatus;
import com.learn.project.md3_ss4.entities.Courses;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Courses, Long> {
    boolean existsByIdAndStatus(Long id, CourseStatus status);
}
