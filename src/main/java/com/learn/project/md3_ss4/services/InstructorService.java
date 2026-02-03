package com.learn.project.md3_ss4.services;

import com.learn.project.md3_ss4.dto.InstructorCreateRequest;
import com.learn.project.md3_ss4.entities.Instructors;
import com.learn.project.md3_ss4.response.ApiResponse;
import com.learn.project.md3_ss4.repositories.InstructorRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {
    @Autowired
    private InstructorRepository instructorRepository;

    @Autowired
    private ModelMapper mapper;

    public ApiResponse<List<Instructors>> findAllInstructors() {
        List<Instructors> instructors = instructorRepository.findAll();
        return new ApiResponse<>(true, "Lấy danh sách giảng viên thành công", instructors);
    }

    public ApiResponse<Instructors> findInstructorById(Long id) {
        Instructors instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy giảng viên với ID: " + id));
        return new ApiResponse<>(true, "Tìm thấy giảng viên", instructor);
    }

    public ApiResponse<Instructors> createInstructor(InstructorCreateRequest request) {
        Instructors instructor = mapper.map(request, Instructors.class);
        Instructors savedInstructor = instructorRepository.save(instructor);

        return new ApiResponse<>(true, "Tạo giảng viên thành công", savedInstructor);
    }
}