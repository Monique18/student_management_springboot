package com.students.student_management_backend.assignment;

import java.time.LocalDate;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.students.student_management_backend.assignmentstudent.AssignmentStudent;
import com.students.student_management_backend.common.BaseEntity;
import com.students.student_management_backend.course.Course;

import jakarta.persistence.*;

@Entity
@Table(name = "assignments")
public class Assignment extends BaseEntity {

     @Id
    @Column(length = 36)
    private String id = UUID.randomUUID().toString();

    @Column(nullable = false)
    private String title;

    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @ManyToOne(optional = false)
    @JoinColumn(name = "course_id")
    @JsonIgnoreProperties({"assignments", "enrollments"})
    private Course course;

    @OneToMany(mappedBy = "assignment", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("assignment")
    private Set<AssignmentStudent> assignmentStudents = new HashSet<>();

      public String getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
    public Set<AssignmentStudent> getAssignmentStudents() { return assignmentStudents; }
    
}
