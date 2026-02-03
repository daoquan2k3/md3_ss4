package com.learn.project.md3_ss4.controllers;

import com.learn.project.md3_ss4.dto.InstructorCreateRequest;
import com.learn.project.md3_ss4.entities.Instructors;
import com.learn.project.md3_ss4.response.ApiResponse;
import com.learn.project.md3_ss4.services.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    @Autowired
    private InstructorService instructorService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructors>>> getAll() {
        ApiResponse<List<Instructors>> response = instructorService.findAllInstructors();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructors>> getById(@PathVariable Long id) {
        ApiResponse<Instructors> response = instructorService.findInstructorById(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructors>> create(@RequestBody InstructorCreateRequest request) {
        ApiResponse<Instructors> response = instructorService.createInstructor(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
