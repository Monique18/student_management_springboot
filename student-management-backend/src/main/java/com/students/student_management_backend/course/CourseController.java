package com.students.student_management_backend.course;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.students.student_management_backend.course.dto.CreateCourseDto;
import com.students.student_management_backend.course.dto.EnrollStudentDto;
import com.students.student_management_backend.student.Student;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/course")
@Tag(name = "Courses", description = "Course CRUD and enrollment operations")
public class CourseController {

     private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @Operation(summary = "Create course")
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Course create(@Valid @RequestBody CreateCourseDto dto) {
        return courseService.create(dto);
    }

    @Operation(summary = "Get all courses")   //for swagger
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STUDENT')")
    public List<Course> findAll() {
        return courseService.findAll();
    }

     @Operation(summary = "Get course by ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STUDENT')")
    public Course findOne(@PathVariable String id) {
        return courseService.findOne(id);
    }

    @Operation(summary = "Update course")
    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Course update(@PathVariable String id, @Valid @RequestBody CreateCourseDto dto) {
        return courseService.update(id, dto);
    }

    @Operation(summary = "Soft delete course")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable String id) {
        courseService.delete(id);
    }

     @Operation(summary = "Enroll a student into one or more courses")
    @PatchMapping("/enroll/{studentId}")
    @PreAuthorize("hasRole('ADMIN')")
    public Student enroll(@PathVariable String studentId, @Valid @RequestBody EnrollStudentDto dto) {
        return courseService.enrollStudent(studentId, dto.getCourseIds());
    }
    
}
