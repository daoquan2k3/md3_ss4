package com.learn.project.md3_ss4.services;

import com.learn.project.md3_ss4.dto.CourseEnrollmentRequest;
import com.learn.project.md3_ss4.entities.CourseStatus;
import com.learn.project.md3_ss4.entities.Courses;
import com.learn.project.md3_ss4.entities.Students;
import com.learn.project.md3_ss4.entities.StudentEnrollment;
import com.learn.project.md3_ss4.repositories.CourseRepository;
import com.learn.project.md3_ss4.repositories.StudentRepository;
import com.learn.project.md3_ss4.repositories.StudentEnrollmentRepository;
import com.learn.project.md3_ss4.response.ApiResponse;
import com.learn.project.md3_ss4.response.CourseEnrollmentResponse;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentEnrollmentService {
    @Autowired
    private StudentEnrollmentRepository enrollmentRepo;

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

    @Transactional
    public CourseEnrollmentResponse enroll(Long courseId, CourseEnrollmentRequest req) {
        Courses course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Khóa học không tồn tại"));

        if (course.getStatus() != CourseStatus.ACTIVE) {
            throw new RuntimeException("Chỉ được đăng ký vào khóa học đang ACTIVE");
        }

        Students student = studentRepository.findById(req.getStudentId())
                .orElseThrow(() -> new RuntimeException("Sinh viên không tồn tại"));

        if (enrollmentRepo.existsByStudentsIdAndCoursesId(req.getStudentId(), courseId)) {
            throw new RuntimeException("Sinh viên đã có trong khóa học này rồi");
        }

        StudentEnrollment enrollment = new StudentEnrollment();
        enrollment.setCourses(course);
        enrollment.setStudents(student);

        StudentEnrollment saved = enrollmentRepo.save(enrollment);
        return new CourseEnrollmentResponse(student.getId(), course.getId(), saved.getEnrollAt());
    }

    @Transactional
    public void dropout(Long courseId, Long studentId) {
        StudentEnrollment enrollment = enrollmentRepo.findByStudentsIdAndCoursesId(studentId, courseId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thông tin đăng ký"));
        enrollmentRepo.delete(enrollment);
    }

    public List<StudentEnrollment> searchStudentsInCourse(Long courseId, String search) {
        return enrollmentRepo.findStudentsInCourse(courseId, search);
    }
}