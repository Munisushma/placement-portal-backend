package com.placement.placement_portal.model;
import jakarta.persistence.*;

import java.time.LocalDateTime;
@Entity
@Table(name = "applications")

public class Application {
    public enum ApplicationStatus{
        APPLIED,SHORTLISTED,REJECTED,SELECTED;
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private LocalDateTime appliedAt;
    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;
    @ManyToOne
    @JoinColumn(name="student_id")
    private Student student;
    @ManyToOne
    @JoinColumn(name = "drive_id")
    private PlacementDrive placementDrive;
    public long getId(){
        return id;
    }
    public void setId(long id){
        this.id = id;
    }
    public LocalDateTime getAppliedAt(){
        return appliedAt;
    }
    public void setAppliedAt(LocalDateTime appliedAt){
        this.appliedAt=appliedAt;
    }
    public ApplicationStatus getStatus(){
        return status;
    }
    public void setStatus(ApplicationStatus status){
        this.status = status;
    }
    public Student getStudent(){
    return student;
}
public void setStudent(Student student){
    this.student = student;
}

public PlacementDrive getPlacementDrive(){
    return placementDrive;
}
public void setPlacementDrive(PlacementDrive placementDrive){
    this.placementDrive = placementDrive;
}
}
