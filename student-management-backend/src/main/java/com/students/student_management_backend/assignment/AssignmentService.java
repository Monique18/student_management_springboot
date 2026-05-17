package com.students.student_management_backend.assignment;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.students.student_management_backend.assignment.dto.CreateAssignmentDto;
import com.students.student_management_backend.assignmentstudent.AssignmentStudent;
import com.students.student_management_backend.assignmentstudent.AssignmentStudentRepository;
import com.students.student_management_backend.common.ApiException;
import com.students.student_management_backend.course.Course;
import com.students.student_management_backend.course.CourseRepository;
import com.students.student_management_backend.student.Student;
import com.students.student_management_backend.student.StudentRepository;

import jakarta.persistence.EntityNotFoundException;

@Service

public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final AssignmentStudentRepository assignmentStudentRepository;

    public AssignmentService(
            AssignmentRepository assignmentRepository,
            CourseRepository courseRepository,
            StudentRepository studentRepository,
            AssignmentStudentRepository assignmentStudentRepository
    ) {
        this.assignmentRepository = assignmentRepository;
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
        this.assignmentStudentRepository = assignmentStudentRepository;
    }

     public Assignment create(CreateAssignmentDto dto) {
        try {
            Course course = courseRepository.findById(dto.getCourseId())
                    .orElseThrow(() -> new EntityNotFoundException("Course not found"));

            Assignment assignment = new Assignment();
            assignment.setTitle(dto.getTitle());
            assignment.setDueDate(dto.getDueDate());
            assignment.setCourse(course);

            Assignment saved = assignmentRepository.save(assignment);

            if (dto.getStudentIds() != null) {
                for (String studentId : dto.getStudentIds()) {
                    Student student = studentRepository.findById(studentId)
                            .orElseThrow(() -> new EntityNotFoundException("Student not found"));

                             AssignmentStudent link = new AssignmentStudent();
                    link.setAssignment(saved);
                    link.setStudent(student);
                    assignmentStudentRepository.save(link);
                }
            }

            return findOne(saved.getId());
        } catch (DataIntegrityViolationException ex) {
            throw new ApiException("Student is already assigned to this assignment");
        }
    }

    public List<Assignment> findAll() {
        return assignmentRepository.findAll();
    }

     public Assignment findOne(String id) {
        return assignmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Assignment not found"));
    }

    public Assignment update(String id, CreateAssignmentDto dto) {
        Assignment assignment = findOne(id);

        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new EntityNotFoundException("Course not found"));

        assignment.setTitle(dto.getTitle());
        assignment.setDueDate(dto.getDueDate());
        assignment.setCourse(course);

        return assignmentRepository.save(assignment);
    }

     public void delete(String id) {
        assignmentRepository.delete(findOne(id));
    }


}