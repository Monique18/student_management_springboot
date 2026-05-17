package com.students.student_management_backend.enrollment;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EnrollmentRepository extends JpaRepository<Enrollment, String> {

      boolean existsByStudentIdAndCourseId(String studentId, String courseId);
    
}
