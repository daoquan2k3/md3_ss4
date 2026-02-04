package com.learn.project.md3_ss4.services;

import com.learn.project.md3_ss4.dto.CourseCreateRequest;
import com.learn.project.md3_ss4.dto.CourseResponseV2;
import com.learn.project.md3_ss4.dto.CourseUpdateRequest;
import com.learn.project.md3_ss4.entities.CourseStatus;
import com.learn.project.md3_ss4.entities.Courses;
import com.learn.project.md3_ss4.entities.Instructors;
import com.learn.project.md3_ss4.repositories.CourseRepository;
import com.learn.project.md3_ss4.repositories.InstructorRepository;
import com.learn.project.md3_ss4.response.ApiResponse;
import com.learn.project.md3_ss4.response.CourseResponse;
import com.learn.project.md3_ss4.response.PageResponse;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private InstructorRepository instructorRepository;

    @Autowired
    private ModelMapper modelMapper;

    public ApiResponse<List<Courses>> getAllCourses() {
        List<Courses> courses = courseRepository.findAll();
        return new ApiResponse<>(true, "Lấy danh sách thành công", courses);
    }

    public ApiResponse<Courses> createCourse(CourseCreateRequest dto) {
        Instructors instructor = instructorRepository.findById(dto.getInstructorId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy giảng viên với ID: " + dto.getInstructorId()));
        Courses course = modelMapper.map(dto, Courses.class);
        course.setInstructors(instructor);
        Courses savedCourse = courseRepository.save(course);
        return new ApiResponse<>(true, "Tạo khóa học thành công", savedCourse);
    }

    public ApiResponse<Courses> updateCourse(Long id, CourseUpdateRequest dto) {
        Courses existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khóa học để cập nhật!"));

        Instructors instructor = instructorRepository.findById(dto.getInstructorId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy giảng viên!"));
        modelMapper.map(dto, existingCourse);
        existingCourse.setInstructors(instructor);
        existingCourse.setId(id);

        Courses updatedCourse = courseRepository.save(existingCourse);
        return new ApiResponse<>(true, "Cập nhật khóa học thành công", updatedCourse);
    }

    public PageResponse<CourseResponse> getPagedCourses(int page, int size, String sortBy, Sort.Direction direction) {
        int validatedPage = (page < 0) ? 0 : page;
        String validatedSortBy = (sortBy == null || sortBy.isEmpty()) ? "id" : sortBy;

        Pageable pageable = PageRequest.of(validatedPage, size, Sort.by(direction, validatedSortBy));

        Page<CourseResponse> coursePage = courseRepository.findAll(pageable)
                .map(course -> modelMapper.map(course, CourseResponse.class));

        return PageResponse.<CourseResponse>builder()
                .items(coursePage.getContent())
                .page(coursePage.getNumber())
                .size(coursePage.getSize())
                .totalItems(coursePage.getTotalElements())
                .totalPages(coursePage.getTotalPages())
                .isLast(coursePage.isLast())
                .build();
    }

    public PageResponse<CourseResponse> getPagedCoursesByStatus(
            int page, int size, String sortBy, Sort.Direction direction, CourseStatus status) {

        int validatedPage = Math.max(page, 0);
        String validatedSortBy = (sortBy == null || sortBy.isEmpty()) ? "id" : sortBy;

        Pageable pageable = PageRequest.of(validatedPage, size, Sort.by(direction, validatedSortBy));

        Page<CourseResponseV2> coursePage = courseRepository.findAllByStatusV2(status, pageable);

        Page<CourseResponse> responsePage = coursePage.map(course ->
                modelMapper.map(course, CourseResponse.class)
        );

        return PageResponse.<CourseResponse>builder()
                .items(responsePage.getContent())
                .page(responsePage.getNumber())
                .size(responsePage.getSize())
                .totalItems(responsePage.getTotalElements())
                .totalPages(responsePage.getTotalPages())
                .isLast(responsePage.isLast())
                .build();
    }
}