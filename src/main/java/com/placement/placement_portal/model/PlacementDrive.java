package com.placement.placement_portal.model;
import java.time.LocalDate;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.List;
@Entity
@Table(name="drives")

public class PlacementDrive {
    public enum DriveStatus{
    UPCOMING,CLOSED;
}
    @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private long id;
    @NotBlank(message = "jobrole is required")
    private String jobrole;
    private Double minCgpa;
    private Double ctc;
    private String eligibleBranches;
    private LocalDate driveDate;
    @Enumerated(EnumType.STRING)
    private  DriveStatus status;
    @ManyToOne
    @JoinColumn(name="company_id")
    private Company company;
    @OneToMany(mappedBy = "placementDrive")
    private List<Application> applications;
    public long getId(){
        return id;
    }
    public void setId(long id){
        this.id = id;
    }
    public String getJobRole(){
        return jobrole;
    }
    public void setJobRole(String jobrole){
        this.jobrole = jobrole;
    }
    public Double getMinCgpa(){
        return minCgpa;
    }
    public void setMinCgpa(Double minCgpa){
        this.minCgpa = minCgpa;
    }
    public Double getCtc(){
        return ctc;
    }
    public void setCtc(Double ctc){
        this.ctc = ctc;
    }
    public String getEligibleBranches(){
        return eligibleBranches;
    }
    public void setEligibleBranches(String eligibleBranches){
        this.eligibleBranches=eligibleBranches;
    }
    public LocalDate getDriveDate(){
        return driveDate;
    }
    public void setDriveDate(LocalDate driveDate){
        this.driveDate = driveDate;
    }
    public DriveStatus getStatus(){
        return status;
    }
    public void setStatus(DriveStatus status){
        this.status = status;
    }
    public Company getCompany(){
    return company;
}
public void setCompany(Company company){
    this.company = company;
}
public List<Application> getApplications(){
    return applications;
}
public void setApplications(List<Application> applications){
    this.applications = applications;
}
}
