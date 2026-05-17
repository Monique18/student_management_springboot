package com.students.student_management_backend.course.dto;

import java.util.List;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;

public class EnrollStudentDto {
    
    @ArraySchema(schema = @Schema(example = "course-uuid-here"))
    @NotEmpty(message = "At least one course must be selected")
    private List<String> courseIds;

    public List<String> getCourseIds() {
        return courseIds;
    }
}
