package com.students.student_management_backend.profile;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile, String> {
    boolean existsByStudentId(String studentId);
    
}
