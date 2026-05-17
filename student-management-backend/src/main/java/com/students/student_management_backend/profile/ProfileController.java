package com.students.student_management_backend.profile;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.students.student_management_backend.profile.dto.CreateProfileDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/profile")
@Tag(name = "Profiles", description = "Profile CRUD operations")
public class ProfileController {

     private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @Operation(summary = "Create profile")
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Profile create(@Valid @RequestBody CreateProfileDto dto) {
        return profileService.create(dto);
    }

    @Operation(summary = "Get all profiles")
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STUDENT')")
    public List<Profile> findAll() {
        return profileService.findAll();
    }

     @Operation(summary = "Get profile by ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STUDENT')")
    public Profile findOne(@PathVariable String id) {
        return profileService.findOne(id);
    }

    @Operation(summary = "Update profile")
    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Profile update(@PathVariable String id, @Valid @RequestBody CreateProfileDto dto) {
        return profileService.update(id, dto);
    }

    @Operation(summary = "Delete profile")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable String id) {
        profileService.delete(id);
    }
    
}
