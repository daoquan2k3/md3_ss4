package com.learn.project.md3_ss4.controllers;

import com.learn.project.md3_ss4.dto.CourseEnrollmentRequest;
import com.learn.project.md3_ss4.entities.StudentEnrollment;
import com.learn.project.md3_ss4.response.ApiResponse;
import com.learn.project.md3_ss4.response.CourseEnrollmentResponse;
import com.learn.project.md3_ss4.services.StudentEnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollment")
public class StudentEnrollmentController {
    @Autowired
    private StudentEnrollmentService studentEnrollmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<StudentEnrollment>> enrollStudent(
            @RequestParam Long studentId, @RequestParam Long courseId) {
        ApiResponse<StudentEnrollment> response = studentEnrollmentService.enrollStudent(studentId, courseId);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/enrollments")
    public ResponseEntity<ApiResponse<CourseEnrollmentResponse>> enroll(
            @PathVariable Long courseId,
            @RequestBody CourseEnrollmentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(studentEnrollmentService.enroll(courseId, request)));
    }

    @DeleteMapping("/enrollments/students/{studentId}")
    public ResponseEntity<Void> dropout(
            @PathVariable Long courseId,
            @PathVariable Long studentId) {
        studentEnrollmentService.dropout(courseId, studentId);
        return ResponseEntity.noContent().build(); // Status 204
    }

    @GetMapping("/enrollments/students")
    public ResponseEntity<ApiResponse<List<StudentEnrollment>>> search(
            @PathVariable Long courseId,
            @RequestParam(required = false) String search) {
        return ResponseEntity.ok(ApiResponse.success(studentEnrollmentService.searchStudentsInCourse(courseId, search)));
    }
}
