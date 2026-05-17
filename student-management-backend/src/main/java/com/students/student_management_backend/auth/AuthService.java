package com.students.student_management_backend.auth;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.students.student_management_backend.auth.dto.AuthResponseDto;
import com.students.student_management_backend.auth.dto.LoginDto;
import com.students.student_management_backend.auth.dto.RegisterDto;
import com.students.student_management_backend.common.ApiException;

@Service
public class AuthService {

     private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

     public AuthResponseDto register(RegisterDto dto) {
        try {
            if (userRepository.existsByEmail(dto.getEmail())) {
                throw new ApiException("Email already exists");
            }

            User user = new User();
            user.setName(dto.getName());
            user.setEmail(dto.getEmail());
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
            user.setRole(dto.getRole());

            User saved = userRepository.save(user);

            String token = jwtService.generateToken(saved);

             return new AuthResponseDto(
                    token,
                    new AuthResponseDto.UserDto(
                            saved.getId(),
                            saved.getName(),
                            saved.getEmail(),
                            saved.getRole()
                    )
            );
        } catch (ApiException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiException("Register failed: " + ex.getMessage());
        }
    }

     public AuthResponseDto login(LoginDto dto) {
        try {
            User user = userRepository.findByEmail(dto.getEmail())
                    .orElseThrow(() -> new ApiException("Invalid email or password"));

            if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
                throw new ApiException("Invalid email or password");
            }

            String token = jwtService.generateToken(user);

            return new AuthResponseDto(
                    token,
                    new AuthResponseDto.UserDto(
                            user.getId(),
                            user.getName(),
                            user.getEmail(),
                            user.getRole()
                    )
            );
             } catch (ApiException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiException("Failed to login");
        }
    }

    
}
