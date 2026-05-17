package com.students.student_management_backend.course;

import java.time.LocalDateTime;
import java.util.*;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.students.student_management_backend.assignment.Assignment;
import com.students.student_management_backend.common.BaseEntity;
import com.students.student_management_backend.enrollment.Enrollment;

import jakarta.persistence.*;

@Entity
@Table(name = "Courses")
@SQLDelete(sql = "Update courses SET deleted_at = NOW() WHERE id = ?")
@SQLRestriction("deleted_at IS NULL")
public class Course extends BaseEntity {

     @Id
    @Column(length = 36)
    private String id = UUID.randomUUID().toString();

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("course")
    private Set<Enrollment> enrollments = new HashSet<>();

     @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("course")
    private Set<Assignment> assignments = new HashSet<>();

    public String getId() { 
        return id; 
    }

    public String getTitle() { 
        return title; 
    }
    public void setTitle(String title) { 
        this.title = title; 
    }
    public String getCode() { 
        return code; 
    }
    public void setCode(String code) { 
        this.code = code; 
    }
    public LocalDateTime getDeletedAt() { 
        return deletedAt; 
    }
    public Set<Enrollment> getEnrollments() { 
        return enrollments; 
    }
    public Set<Assignment> getAssignments() {
         return assignments; 
        }

    
}
