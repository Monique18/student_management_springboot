package com.students.student_management_backend.assignmentstudent;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AssignmentStudentRepository extends JpaRepository<AssignmentStudent, String>{
    
    boolean existsByAssignmentIdAndStudentId(String assignmentId, String studentId);
}
