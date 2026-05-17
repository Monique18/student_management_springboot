package com.students.student_management_backend.student;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, String> {
     boolean existsByEmail(String email);
    
}
