package com.students.student_management_backend.student;

import java.util.List;

//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.students.student_management_backend.student.dto.CreateStudentDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/student")
@Tag(name = "Students", description = "Student CRUD operations")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @Operation(summary = "Create student")
    @PostMapping
    //@PreAuthorize("hasRole('ADMIN')")
    public Student create(@Valid @RequestBody CreateStudentDto dto) {
        return studentService.create(dto);
    }

    @Operation(summary = "Get all students")
    @GetMapping
    //@PreAuthorize("hasAnyRole('ADMIN', 'STUDENT')")
    public List<Student> findAll() {
        return studentService.findAll();
    }

    @Operation(summary = "Get student by ID")
    @GetMapping("/{id}")
    //@PreAuthorize("hasAnyRole('ADMIN', 'STUDENT')")
    public Student findOne(@PathVariable String id) {
        return studentService.findOne(id);
    }

     @Operation(summary = "Update student")
    @PatchMapping("/{id}")
   // @PreAuthorize("hasRole('ADMIN')")
    public Student update(@PathVariable String id, @Valid @RequestBody CreateStudentDto dto) {
        return studentService.update(id, dto);
    }

    @Operation(summary = "Delete student")
    @DeleteMapping("/{id}")
    //@PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable String id) {
        studentService.delete(id);
    }
    
}
