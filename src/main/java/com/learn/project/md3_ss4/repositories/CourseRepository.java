package com.learn.project.md3_ss4.repositories;

import com.learn.project.md3_ss4.entities.Courses;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Courses, Long> {
}
