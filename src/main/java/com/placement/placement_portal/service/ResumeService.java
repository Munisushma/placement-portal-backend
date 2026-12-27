package com.placement.placement_portal.service;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.placement.placement_portal.dto.ResumeResponse;
import com.placement.placement_portal.model.Resume;
import com.placement.placement_portal.model.Student;
import com.placement.placement_portal.repository.ResumeRepository;
import com.placement.placement_portal.repository.StudentRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ResumeService {

    private final ResumeRepository resumeRepository;
    private final StudentRepository studentRepository;

    private final String uploadDir = "uploads/resumes/";

    public ResumeService(ResumeRepository resumeRepository, StudentRepository studentRepository) {
        this.resumeRepository = resumeRepository;
        this.studentRepository = studentRepository;
    }

    public ResumeResponse uploadResume(MultipartFile file) throws IOException {

        String studentEmail = SecurityContextHolder.getContext().getAuthentication().getName();

        Student student = studentRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Files.createDirectories(Paths.get(uploadDir));

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path filePath = Paths.get(uploadDir + fileName);
        Files.write(filePath, file.getBytes());

        Resume resume = resumeRepository.findByStudentId(student.getId())
                .orElse(new Resume());

        resume.setStudent(student);
        resume.setFileUrl(filePath.toString());
        resume.setUploadedAt(LocalDateTime.now());

        Resume saved = resumeRepository.save(resume);

        ResumeResponse response = new ResumeResponse();
        response.setId(saved.getId());
        response.setFileUrl(saved.getFileUrl());
        response.setUploadedAt(saved.getUploadedAt());

        return response;
    }
}