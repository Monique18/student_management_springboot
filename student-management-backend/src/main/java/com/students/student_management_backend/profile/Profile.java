package com.students.student_management_backend.profile;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.students.student_management_backend.common.BaseEntity;
import com.students.student_management_backend.student.Student;

import jakarta.persistence.*;

@Entity
@Table(name = "profiles")
public class Profile extends BaseEntity {

     @Id
    @Column(length = 36)
    private String id = UUID.randomUUID().toString();

    private String bio;

    @Column(name = "avatar_url")
    private String avatarUrl;

    @OneToOne
    @JoinColumn(name = "student_id", nullable = false, unique = true)
    @JsonIgnoreProperties("profile")
    private Student student;

    public String getId() { 
        return id;
     }

    public String getBio() { 
        return bio;
     }

    public void setBio(String bio) {
         this.bio = bio;
         }

     public String getAvatarUrl() { 
        return avatarUrl;
     }

    public void setAvatarUrl(String avatarUrl) { 
        this.avatarUrl = avatarUrl; 
    }

    public Student getStudent() { 
        return student;
     }

    public void setStudent(Student student) { 
        this.student = student; 
    }
    
}
