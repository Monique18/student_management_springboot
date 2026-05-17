package com.students.student_management_backend.student;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.students.student_management_backend.common.ApiException;
import com.students.student_management_backend.student.dto.CreateStudentDto;


import jakarta.persistence.EntityNotFoundException;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student create(CreateStudentDto dto) {
        try {
            if (studentRepository.existsByEmail(dto.getEmail())) {
                throw new ApiException("Student email already exists");
            }

             Student student = new Student();
            student.setName(dto.getName());
            student.setEmail(dto.getEmail());

            return studentRepository.save(student);
        } catch (ApiException ex) {
            throw ex;
        } catch (DataIntegrityViolationException ex) {
            throw new ApiException("Student email already exists");
        } catch (Exception ex) {
            throw new ApiException("Failed to create student");
        }
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Student findOne(String id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));
    }

    public Student update(String id, CreateStudentDto dto) {
        try {
            Student student = findOne(id);
            student.setName(dto.getName());
            student.setEmail(dto.getEmail());
            return studentRepository.save(student);
        } catch (DataIntegrityViolationException ex) {
            throw new ApiException("Student email already exists");
        }
    }

    public void delete(String id) {
        Student student = findOne(id);
        studentRepository.delete(student);
    }
    
}
