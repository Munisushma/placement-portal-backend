package com.placement.placement_portal.model;
import java.time.LocalDateTime;

import jakarta.persistence.*;
@Entity
@Table(name = "resumes")
public class Resume {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private LocalDateTime uploadedAt;
    private String fileUrl;
    @OneToOne
    @JoinColumn(name = "student_id",unique = true)
    private Student student;
    public long getId(){
        return id;
    }
    public void setId(long id){
        this.id = id;
    }
    public LocalDateTime getUploadedAt(){
        return uploadedAt;
    }
    public void setUploadedAt(LocalDateTime uploadedAt){
        this.uploadedAt = uploadedAt;
    }
    public String getFileUrl(){
        return fileUrl;
    }
    public void setFileUrl(String fileUrl){
        this.fileUrl = fileUrl;
    }
    public Student getStudent(){
        return student;
    }
    public void setStudent(Student student){
        this.student = student;
    }
}
