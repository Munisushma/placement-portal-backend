package com.placement.placement_portal.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public class DriveCreateRequest {

    @NotBlank(message = "Job role is required")
    private String jobRole;

    private Double minCgpa;
    private Double ctc;
    private String eligibleBranches;
    private LocalDate driveDate;

    public String getJobRole() { return jobRole; }
    public void setJobRole(String jobRole) { this.jobRole = jobRole; }
    public Double getMinCgpa() { return minCgpa; }
    public void setMinCgpa(Double minCgpa) { this.minCgpa = minCgpa; }
    public Double getCtc() { return ctc; }
    public void setCtc(Double ctc) { this.ctc = ctc; }
    public String getEligibleBranches() { return eligibleBranches; }
    public void setEligibleBranches(String eligibleBranches) { this.eligibleBranches = eligibleBranches; }
    public LocalDate getDriveDate() { return driveDate; }
    public void setDriveDate(LocalDate driveDate) { this.driveDate = driveDate; }
}