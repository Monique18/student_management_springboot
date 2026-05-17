package com.students.student_management_backend.enrollment;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.students.student_management_backend.common.BaseEntity;
import com.students.student_management_backend.course.Course;
import com.students.student_management_backend.student.Student;

import jakarta.persistence.*;

@Entity
@Table( 
            
        name = "enrollments",
        uniqueConstraints = @UniqueConstraint(
            name = "Uk_student_course",
            columnNames = {"student_id", "course_id"}
        )
)
 
public class Enrollment  extends BaseEntity {

     @Id
    @Column(length = 36)
    private String id = UUID.randomUUID().toString();

    @ManyToOne(optional = false)
    @JoinColumn(name = "student_id")
    @JsonIgnoreProperties({"enrollments", "assignmentStudents", "profile"})
    private Student student;

    @ManyToOne(optional = false)
    @JoinColumn(name = "course_id")
    @JsonIgnoreProperties({"enrollments", "assignments"})
    private Course course;

     public String getId() { 
        return id; 
    }
    public Student getStudent() { 
        return student; 
    }
    public void setStudent(Student student) { 
        this.student = student; 
    }
    public Course getCourse() { 
        return course; 
    }
    public void setCourse(Course course) { 
        this.course = course; 
    }
}

    

