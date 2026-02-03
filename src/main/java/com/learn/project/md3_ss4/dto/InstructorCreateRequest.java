package com.learn.project.md3_ss4.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InstructorCreateRequest {
    private String name;
    private String email;
    private Long courseId;
}
