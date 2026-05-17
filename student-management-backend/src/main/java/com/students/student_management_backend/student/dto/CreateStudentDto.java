package com.students.student_management_backend.student.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

public class CreateStudentDto {

    @Schema(example = "Sylvia")
    @NotBlank(message = "Student name is required")
    private String name;

    @Schema(example = "sylvia@example.com")
    @Email(message = "Email must be valid")
    @NotBlank(message = "Student email is required")
    private String email;

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
    
}
