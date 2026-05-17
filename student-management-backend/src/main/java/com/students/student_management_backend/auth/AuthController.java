package com.students.student_management_backend.auth;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import com.students.student_management_backend.auth.dto.AuthResponseDto;
import com.students.student_management_backend.auth.dto.LoginDto;
import com.students.student_management_backend.auth.dto.RegisterDto;

@RestController
@RequestMapping("/auth")
@Tag(name = "Authorization", description = "Register and Login")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @Operation(summary = "Register user")
    @PostMapping("/register")
    public AuthResponseDto register(@Valid @RequestBody RegisterDto dto) {
        return authService.register(dto);
    }

    @Operation(summary = "Login user")
    @PostMapping("/login")
    public AuthResponseDto login(@Valid @RequestBody LoginDto dto) {
        return authService.login(dto);
    }
    
}
