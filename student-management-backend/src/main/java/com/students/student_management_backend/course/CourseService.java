package com.students.student_management_backend.course;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.students.student_management_backend.common.ApiException;
import com.students.student_management_backend.course.dto.CreateCourseDto;
import com.students.student_management_backend.enrollment.Enrollment;
import com.students.student_management_backend.enrollment.EnrollmentRepository;
import com.students.student_management_backend.student.Student;
import com.students.student_management_backend.student.StudentRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final EnrollmentRepository enrollmentRepository;

    public CourseService(
            CourseRepository courseRepository,
            StudentRepository studentRepository,
            EnrollmentRepository enrollmentRepository
    ) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

     public Course create(CreateCourseDto dto) {
        try {
            if (courseRepository.existsByCode(dto.getCode())) {
                throw new ApiException("Course code already exists");
            }

            Course course = new Course();
            course.setTitle(dto.getTitle());
            course.setCode(dto.getCode());

            return courseRepository.save(course);
        } catch (ApiException ex) {
            throw ex;
        } catch (DataIntegrityViolationException ex) {
            throw new ApiException("Course code already exists");
        }
    }

     public List<Course> findAll() {
        return courseRepository.findAll();
    }

    public Course findOne(String id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Course not found"));
    }

    public Course update(String id, CreateCourseDto dto) {
        Course course = findOne(id);
        course.setTitle(dto.getTitle());
        course.setCode(dto.getCode());
        return courseRepository.save(course);
    }

     public void delete(String id) {
        courseRepository.delete(findOne(id));
    }

    public Student enrollStudent(String studentId, List<String> courseIds) {
        try {
            Student student = studentRepository.findById(studentId)
                    .orElseThrow(() -> new EntityNotFoundException("Student not found"));

            for (String courseId : courseIds) {
                if (enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId)) {
                    throw new ApiException("Student is already enrolled in this course");
                }

                Course course = courseRepository.findById(courseId)
                        .orElseThrow(() -> new EntityNotFoundException("Course not found"));

                Enrollment enrollment = new Enrollment();
                enrollment.setStudent(student);
                enrollment.setCourse(course);

                enrollmentRepository.save(enrollment);
            }

            return studentRepository.findById(studentId)
                    .orElseThrow(() -> new EntityNotFoundException("Student not found"));
        } catch (ApiException ex) {
            throw ex;
        } catch (DataIntegrityViolationException ex) {
            throw new ApiException("Duplicate enrollment is not allowed");
        }
    }

    
}
