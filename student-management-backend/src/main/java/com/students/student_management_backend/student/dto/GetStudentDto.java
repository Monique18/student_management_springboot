package com.students.student_management_backend.student.dto;

import java.time.LocalDateTime;
import java.util.List;

public class GetStudentDto {

    private String id;
    private String name;
    private String email;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<String> courses;

    //Constructor
    public GetStudentDto(
            String id,
            String name,
            String email,
            LocalDateTime createdAt,
            LocalDateTime updatedAt,
            List<String> courses

             ) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.courses = courses;
    }

    //getters: gets the data
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public List<String> getCourses() { return courses; }
    
}
