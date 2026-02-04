package com.learn.project.md3_ss4.repositories;

import com.learn.project.md3_ss4.dto.CourseResponseV2;
import com.learn.project.md3_ss4.entities.CourseStatus;
import com.learn.project.md3_ss4.entities.Courses;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.data.domain.Pageable;

public interface CourseRepository extends JpaRepository<Courses, Long> {
    boolean existsByIdAndStatus(Long id, CourseStatus status);

    @Query("SELECT c FROM Courses c WHERE c.status = :status")
    Page<Courses> findAllByStatus (@Param("status") CourseStatus status, Pageable pageable);

    @Query("""
        select new com.learn.project.md3_ss4.dto.CourseResponseV2(
            c.id,
                c.title,
                    c.status
            )
                from Courses c 
                where c.status = :status
    """)
    Page<CourseResponseV2> findAllByStatusV2(
            @Param("status") CourseStatus status, Pageable pageable
    );
}
