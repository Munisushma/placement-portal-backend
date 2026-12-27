package com.placement.placement_portal.service;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.placement.placement_portal.dto.ApplicationCreateRequest;
import com.placement.placement_portal.dto.ApplicationResponse;
import com.placement.placement_portal.model.Application;
import com.placement.placement_portal.model.PlacementDrive;
import com.placement.placement_portal.model.Student;
import com.placement.placement_portal.repository.ApplicationRepository;
import com.placement.placement_portal.repository.PlacementDriveRepository;
import com.placement.placement_portal.repository.StudentRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final StudentRepository studentRepository;
    private final PlacementDriveRepository placementDriveRepository;

    public ApplicationService(ApplicationRepository applicationRepository,
                               StudentRepository studentRepository,
                               PlacementDriveRepository placementDriveRepository) {
        this.applicationRepository = applicationRepository;
        this.studentRepository = studentRepository;
        this.placementDriveRepository = placementDriveRepository;
    }

    public ApplicationResponse apply(ApplicationCreateRequest request) {

        String studentEmail = SecurityContextHolder.getContext().getAuthentication().getName();

        Student student = studentRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        PlacementDrive drive = placementDriveRepository.findById(request.getDriveId())
                .orElseThrow(() -> new RuntimeException("Drive not found"));

        Application application = new Application();
        application.setStudent(student);
        application.setPlacementDrive(drive);
        application.setStatus(Application.ApplicationStatus.APPLIED);
        application.setAppliedAt(LocalDateTime.now());

        Application saved = applicationRepository.save(application);

        ApplicationResponse response = new ApplicationResponse();
        response.setId(saved.getId());
        response.setStudentName(saved.getStudent().getName());
        response.setJobRole(saved.getPlacementDrive().getJobRole());
        response.setCompanyName(saved.getPlacementDrive().getCompany().getName());
        response.setStatus(saved.getStatus().name());
        response.setAppliedAt(saved.getAppliedAt());

        return response;
    }
    private ApplicationResponse toResponse(Application a) {
    ApplicationResponse r = new ApplicationResponse();
    r.setId(a.getId());
    r.setStudentName(a.getStudent().getName());
    r.setStudentDepartment(a.getStudent().getDepartment());
    r.setStudentCgpa(a.getStudent().getCgpa());
    r.setJobRole(a.getPlacementDrive().getJobRole());
    r.setCompanyName(a.getPlacementDrive().getCompany().getName());
    r.setStatus(a.getStatus().name());
    r.setAppliedAt(a.getAppliedAt());
    return r;
}

public List<ApplicationResponse> listMyApplications() {
    String email = SecurityContextHolder.getContext().getAuthentication().getName();
    Student student = studentRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Student not found"));
    return applicationRepository.findByStudentId(student.getId())
            .stream().map(this::toResponse).toList();
}

public List<ApplicationResponse> listApplicants(Long driveId) {
    String email = SecurityContextHolder.getContext().getAuthentication().getName();
    PlacementDrive drive = placementDriveRepository.findById(driveId)
            .orElseThrow(() -> new RuntimeException("Drive not found"));
    if (!drive.getCompany().getEmail().equals(email)) {
        throw new RuntimeException("Not your drive");
    }
    return applicationRepository.findByPlacementDriveId(driveId)
            .stream().map(this::toResponse).toList();
}

public ApplicationResponse updateStatus(Long applicationId, String status) {
    String email = SecurityContextHolder.getContext().getAuthentication().getName();
    Application application = applicationRepository.findById(applicationId)
            .orElseThrow(() -> new RuntimeException("Application not found"));
    if (!application.getPlacementDrive().getCompany().getEmail().equals(email)) {
        throw new RuntimeException("Not your drive");
    }
    try {
        application.setStatus(Application.ApplicationStatus.valueOf(status.toUpperCase()));
    } catch (IllegalArgumentException e) {
        throw new RuntimeException("Invalid status");
    }
    return toResponse(applicationRepository.save(application));
}
}