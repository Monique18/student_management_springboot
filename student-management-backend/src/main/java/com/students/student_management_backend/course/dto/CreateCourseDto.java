package com.students.student_management_backend.course.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public class CreateCourseDto {
    
    @Schema(example = "Programming")
    @NotBlank(message = "Course title is required")
    private String title;

    @Schema(example = "CS301")
    @NotBlank(message = "Course code is required")
    private String code;

    public String getTitle() { 
        return title; 
    }
    public String getCode() { 
        return code; 
    }
}

