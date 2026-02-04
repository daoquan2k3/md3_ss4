package com.learn.project.md3_ss4.dto;

import com.learn.project.md3_ss4.entities.CourseStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CourseResponseV2 {
    private Long id;
    private String title;
    private CourseStatus status;
}
