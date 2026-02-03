package com.learn.project.md3_ss4.repositories;

import com.learn.project.md3_ss4.entities.StudentEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentEnrollmentRepository extends JpaRepository<StudentEnrollment,Long> {
    boolean existsByStudentsIdAndCoursesId(Long studentId, Long courseId);

    Optional<StudentEnrollment> findByStudentsIdAndCoursesId(Long studentId, Long courseId);

    @Query("SELECT e FROM StudentEnrollment e WHERE e.courses.id = :courseId " +
            "AND (:search IS NULL OR e.students.name LIKE %:search%)")
    List<StudentEnrollment> findStudentsInCourse(@Param("courseId") Long courseId, @Param("search") String search);
}
