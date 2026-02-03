package com.learn.project.md3_ss4.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CourseEnrollmentResponse {
    private Long courseId;
    private Long studentId;
    private LocalDateTime enrolledAt;
}
