package com.learn.project.md3_ss4.controllers;

import com.learn.project.md3_ss4.entities.StudentEnrollment;
import com.learn.project.md3_ss4.response.ApiResponse;
import com.learn.project.md3_ss4.services.StudentEnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
}
