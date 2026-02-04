package com.learn.project.md3_ss4.controllers;

import com.learn.project.md3_ss4.dto.CourseCreateRequest;
import com.learn.project.md3_ss4.dto.CourseUpdateRequest;
import com.learn.project.md3_ss4.entities.Courses;
import com.learn.project.md3_ss4.response.ApiResponse;
import com.learn.project.md3_ss4.response.CourseResponse;
import com.learn.project.md3_ss4.response.PageResponse;
import com.learn.project.md3_ss4.services.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Courses>>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Courses>> create(@RequestBody CourseCreateRequest request) {
        ApiResponse<Courses> response = courseService.createCourse(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Courses>> update(
            @PathVariable Long id, @RequestBody CourseUpdateRequest request) {
        ApiResponse<Courses> response = courseService.updateCourse(id, request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/paged")
    public ResponseEntity<ApiResponse<PageResponse<CourseResponse>>> getPagedCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") Sort.Direction direction) {

        PageResponse<CourseResponse> data = courseService.getPagedCourses(page, size, sortBy, direction);

        return ResponseEntity.ok(ApiResponse.success(data));
    }
}