package com.learn.project.md3_ss4.services;

import com.learn.project.md3_ss4.entities.Courses;
import com.learn.project.md3_ss4.entities.Students;
import com.learn.project.md3_ss4.entities.StudentEnrollment;
import com.learn.project.md3_ss4.repositories.CourseRepository;
import com.learn.project.md3_ss4.repositories.StudentRepository;
import com.learn.project.md3_ss4.repositories.StudentEnrollmentRepository;
import com.learn.project.md3_ss4.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentEnrollmentService {
    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private StudentEnrollmentRepository enrollmentRepository;

    public ApiResponse<StudentEnrollment> enrollStudent(Long studentId, Long courseId) {
        Students student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên với ID: " + studentId));

        Courses course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khóa học với ID: " + courseId));

        StudentEnrollment enrollment = new StudentEnrollment();
        enrollment.setStudents(student);
        enrollment.setCourses(course);
        StudentEnrollment savedEnrollment = enrollmentRepository.save(enrollment);

        return new ApiResponse<>(true, "Sinh viên đã đăng ký khóa học thành công", savedEnrollment);
    }
}