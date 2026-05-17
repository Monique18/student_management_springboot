package com.students.student_management_backend.assignment.dto;

import java.time.LocalDate;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

public class CreateAssignmentDto {

    @Schema(example = "Assignment 1")
    @NotBlank(message = "Assignment title is required")
    private String title;

    @Schema(example = "2026-06-10")
    @NotNull(message = "Due date is required")
    private LocalDate dueDate;

    @Schema(example = "course-uuid-here")
    @NotBlank(message = "Course ID is required")
    private String courseId;

    private List<String> studentIds;

    public String getTitle() { 
        return title; 
    }
    public LocalDate getDueDate() { 
        return dueDate; 
    }
    public String getCourseId() {
         return courseId; 
        }
    public List<String> getStudentIds() {
         return studentIds; 
        }
    
}
