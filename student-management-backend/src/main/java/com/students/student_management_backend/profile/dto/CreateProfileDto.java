package com.students.student_management_backend.profile.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public class CreateProfileDto {

    @Schema(example = "Computer Science student")
    private String bio;

    @Schema(example = "https://example.com/avatar.png")
    private String avatarUrl;

    @Schema(example = "student-uuid-here")
    @NotNull(message = "Student ID is required")
    private String studentId;

    public String getBio() { 
        return bio; 
    }
    public String getAvatarUrl() { 
        return avatarUrl; 
    }
    public String getStudentId() { 
        return studentId; 
    }
    
}
