package com.placement.placement_portal.service;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.placement.placement_portal.dto.DriveCreateRequest;
import com.placement.placement_portal.dto.DriveResponse;
import com.placement.placement_portal.model.Company;
import com.placement.placement_portal.model.PlacementDrive;
import com.placement.placement_portal.repository.CompanyRepository;
import com.placement.placement_portal.repository.PlacementDriveRepository;

@Service
public class PlacementDriveService {

    private final PlacementDriveRepository placementDriveRepository;
    private final CompanyRepository companyRepository;

    public PlacementDriveService(PlacementDriveRepository placementDriveRepository, CompanyRepository companyRepository) {
        this.placementDriveRepository = placementDriveRepository;
        this.companyRepository = companyRepository;
    }
    private DriveResponse toResponse(PlacementDrive d) {
    DriveResponse r = new DriveResponse();
    r.setId(d.getId());
    r.setJobRole(d.getJobRole());
    r.setMinCgpa(d.getMinCgpa());
    r.setCtc(d.getCtc());
    r.setEligibleBranches(d.getEligibleBranches());
    r.setDriveDate(d.getDriveDate());
    r.setStatus(d.getStatus().name());
    r.setCompanyName(d.getCompany().getName());
    return r;
}

public List<DriveResponse> listOpenDrives() {
    return placementDriveRepository.findByStatus(PlacementDrive.DriveStatus.UPCOMING)
            .stream().map(this::toResponse).toList();
}

public List<DriveResponse> listMyDrives() {
    String email = SecurityContextHolder.getContext().getAuthentication().getName();
    Company company = companyRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Company not found"));
    return placementDriveRepository.findByCompanyId(company.getId())
            .stream().map(this::toResponse).toList();
}

    public DriveResponse createDrive(DriveCreateRequest request) {

        String companyEmail = SecurityContextHolder.getContext().getAuthentication().getName();

        Company company = companyRepository.findByEmail(companyEmail)
                .orElseThrow(() -> new RuntimeException("Company not found"));

        PlacementDrive drive = new PlacementDrive();
        drive.setJobRole(request.getJobRole());
        drive.setMinCgpa(request.getMinCgpa());
        drive.setCtc(request.getCtc());
        drive.setEligibleBranches(request.getEligibleBranches());
        drive.setDriveDate(request.getDriveDate());
        drive.setStatus(PlacementDrive.DriveStatus.UPCOMING);
        drive.setCompany(company);

        PlacementDrive saved = placementDriveRepository.save(drive);

        DriveResponse response = new DriveResponse();
        response.setId(saved.getId());
        response.setJobRole(saved.getJobRole());
        response.setMinCgpa(saved.getMinCgpa());
        response.setCtc(saved.getCtc());
        response.setEligibleBranches(saved.getEligibleBranches());
        response.setDriveDate(saved.getDriveDate());
        response.setStatus(saved.getStatus().name());
        response.setCompanyName(saved.getCompany().getName());
        

        return response;
    }
}