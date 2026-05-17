package com.students.student_management_backend.auth.dto;

import com.students.student_management_backend.auth.Role;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

public class RegisterDto {

    @Schema(example = "Admin User")
    @NotBlank(message = "Name is required")
    private String name;

    @Schema(example = "admin@example.com")
    @Email(message = "Email must be valid")
    @NotBlank(message = "Email is required")
    private String email;

    @Schema(example = "password123")
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    @Schema(example = "ADMIN")
    @NotNull(message = "Role is required")
    private Role role;

     public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Role getRole() {
        return role;
    }
    
}
