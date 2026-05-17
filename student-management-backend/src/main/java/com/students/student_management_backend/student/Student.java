package com.students.student_management_backend.student;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.*;



import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.students.student_management_backend.assignmentstudent.AssignmentStudent;
import com.students.student_management_backend.common.BaseEntity;
import com.students.student_management_backend.enrollment.Enrollment;
import com.students.student_management_backend.profile.Profile;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student extends BaseEntity {

    @Id
    @Column(length = 36)
    private String id = UUID.randomUUID().toString();

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("student")
    private Profile profile;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    //@JsonIgnoreProperties("student")
    private Set<Enrollment> enrollments = new HashSet<>();

     @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
     //@JsonIgnoreProperties("student")
    private Set<AssignmentStudent> assignmentStudents = new HashSet<>();

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Profile getProfile() {
        return profile;
    }

    public Set<Enrollment> getEnrollments() {
        return enrollments;
    }

      public Set<AssignmentStudent> getAssignmentStudents() {
        return assignmentStudents;
    }

    
}
