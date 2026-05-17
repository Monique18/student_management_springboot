package com.students.student_management_backend.auth.dto;

import com.students.student_management_backend.auth.Role;

public class AuthResponseDto {

      private String access_token;
    private UserDto user;

    public AuthResponseDto(String access_token, UserDto user) {
        this.access_token = access_token;
        this.user = user;
    }

    public String getAccess_token() {
        return access_token;
    }

    public UserDto getUser() {
        return user;
    }

     public static class UserDto {
        private String id;
        private String name;
        private String email;
        private Role role;

        public UserDto(String id, String name, String email, Role role) {
            this.id = id;
            this.name = name;
            this.email = email;
            this.role = role;
        }

        public String getId() {
            return id;
        }

         public String getName() {
            return name;
        }

        public String getEmail() {
            return email;
        }

        public Role getRole() {
            return role;
        }
    }
    
}
