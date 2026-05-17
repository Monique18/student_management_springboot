package com.students.student_management_backend.assignmentstudent;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.students.student_management_backend.assignment.Assignment;
import com.students.student_management_backend.common.BaseEntity;
import com.students.student_management_backend.student.Student;

import jakarta.persistence.*;

@Entity
@Table(
        name = "assignment_students",
        uniqueConstraints = @UniqueConstraint(
            name = "uk_assignment_student",
            columnNames = {"assignment_id", "student_id"}
        )
)
public class AssignmentStudent extends BaseEntity {

    @Id
    @Column(length = 36)
    private String id = UUID.randomUUID().toString();

    @ManyToOne(optional = false)
    @JoinColumn(name = "assignment_id")
    @JsonIgnoreProperties("assignmentStudents")
    private Assignment assignment;

    @ManyToOne(optional = false)
    @JoinColumn(name = "student_id")
    @JsonIgnoreProperties({"assignmentStudents", "enrollments", "profile"})
    private Student student;

    public String getId() { 
        return id;
     }
    public Assignment getAssignment() { 
        return assignment; 
    }
    public void setAssignment(Assignment assignment) { 
        this.assignment = assignment; 
    }
    public Student getStudent() { 
        return student;
     }
    public void setStudent(Student student) { 
        this.student = student; 
    }
    
}
