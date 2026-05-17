package com.students.student_management_backend.assignment;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.students.student_management_backend.assignment.dto.CreateAssignmentDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/assignment")
@Tag(name = "Assignments", description = "Assignment CRUD operations")
public class AssignmentController {

     private final AssignmentService assignmentService;

    public AssignmentController(AssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    @Operation(summary = "Create assignment")
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Assignment create(@Valid @RequestBody CreateAssignmentDto dto) {
        return assignmentService.create(dto);
    }

    @Operation(summary = "Get all assignments")
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STUDENT')")
    public List<Assignment> findAll() {
        return assignmentService.findAll();
    }

     @Operation(summary = "Get assignment by ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STUDENT')")
    public Assignment findOne(@PathVariable String id) {
        return assignmentService.findOne(id);
    }

    @Operation(summary = "Update assignment")
    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Assignment update(@PathVariable String id, @Valid @RequestBody CreateAssignmentDto dto) {
        return assignmentService.update(id, dto);
    }

    @Operation(summary = "Delete assignment")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable String id) {
        assignmentService.delete(id);
    }
    
}
