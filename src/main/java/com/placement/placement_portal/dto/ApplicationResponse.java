package com.placement.placement_portal.dto;

import java.time.LocalDateTime;

public class ApplicationResponse {

    private Long id;
    private String studentName;
    private String jobRole;
    private String companyName;
    private String status;
    private LocalDateTime appliedAt;
    private String studentDepartment;
private Double studentCgpa;

public String getStudentDepartment() { return studentDepartment; }
public void setStudentDepartment(String studentDepartment) { this.studentDepartment = studentDepartment; }
public Double getStudentCgpa() { return studentCgpa; }
public void setStudentCgpa(Double studentCgpa) { this.studentCgpa = studentCgpa; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getJobRole() { return jobRole; }
    public void setJobRole(String jobRole) { this.jobRole = jobRole; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getAppliedAt() { return appliedAt; }
    public void setAppliedAt(LocalDateTime appliedAt) { this.appliedAt = appliedAt; }

}