package com.students.student_management_backend.profile;

import java.util.List;

import org.springframework.stereotype.Service;

import com.students.student_management_backend.common.ApiException;
import com.students.student_management_backend.profile.dto.CreateProfileDto;
import com.students.student_management_backend.student.Student;
import com.students.student_management_backend.student.StudentRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ProfileService {

     private final ProfileRepository profileRepository;
    private final StudentRepository studentRepository;

    public ProfileService(ProfileRepository profileRepository, StudentRepository studentRepository) {
        this.profileRepository = profileRepository;
        this.studentRepository = studentRepository;
    }

    public Profile create(CreateProfileDto dto) {
        try {
            if (profileRepository.existsByStudentId(dto.getStudentId())) {
                throw new ApiException("This student already has a profile");
            }

            Student student = studentRepository.findById(dto.getStudentId())
                    .orElseThrow(() -> new EntityNotFoundException("Student not found"));

                    Profile profile = new Profile();
            profile.setBio(dto.getBio());
            profile.setAvatarUrl(dto.getAvatarUrl());
            profile.setStudent(student);

            return profileRepository.save(profile);
        } catch (ApiException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiException("Failed to create profile");
        }
    }

    public List<Profile> findAll() {
        return profileRepository.findAll();
    }

    public Profile findOne(String id) {
        return profileRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Profile not found"));
    }

    public Profile update(String id, CreateProfileDto dto) {
        Profile profile = findOne(id);
        profile.setBio(dto.getBio());
        profile.setAvatarUrl(dto.getAvatarUrl());
        return profileRepository.save(profile);
    }

    public void delete(String id) {
        profileRepository.delete(findOne(id));
    }

    
}
