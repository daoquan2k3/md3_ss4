package com.learn.project.md3_ss4.repositories;

import com.learn.project.md3_ss4.entities.Instructors;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructorRepository extends JpaRepository<Instructors, Long> {
}
