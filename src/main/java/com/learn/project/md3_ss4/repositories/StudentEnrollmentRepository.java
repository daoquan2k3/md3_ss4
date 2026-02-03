package com.learn.project.md3_ss4.repositories;

import com.learn.project.md3_ss4.entities.StudentEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentEnrollmentRepository extends JpaRepository<StudentEnrollment,Long> {
}
