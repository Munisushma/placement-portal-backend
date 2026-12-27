package com.placement.placement_portal.model;
import java.time.LocalDateTime;

import jakarta.persistence.*;
@Entity
@Table(name = "resume_analysis")
public class ResumeAnalysis {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private LocalDateTime analyzedAt;
    @Column(columnDefinition = "TEXT")
    private String missingSkills;
    @Column(columnDefinition = "TEXT")
    private String suggestions;
    private Integer score;
    @OneToOne
    @JoinColumn(name = "resume_id",unique = true)
    private Resume resume;
    public long getId(){
        return id;
    }
    public void setId(long id){
        this.id = id;
    }
    public LocalDateTime getAnalyzedAt(){
        return analyzedAt;
    }
    public void setAnalyzedAt(LocalDateTime analyzedAt){
        this.analyzedAt = analyzedAt;
    }
    public String getMissingSkills(){
        return missingSkills;
    }
    public void setMissingSkills(String missingSkills){
        this.missingSkills = missingSkills;
    }
    public String getSuggestions(){
        return suggestions;
    }
    public void setSuggestions(String suggestions){
        this.suggestions = suggestions;
    }
    public Integer getScore(){
        return score;
    }
    public void setScore(Integer score){
        this.score = score;
    }
    public Resume getResume(){
        return resume;
    }
    public void setResume(Resume resume){
        this.resume = resume;
    }
}
