package com.placement.placement_portal.dto;

import java.time.LocalDateTime;

public class ResumeAnalysisResponse {

    private Integer score;
    private String missingSkills;
    private String suggestions;
    private LocalDateTime analyzedAt;

    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }
    public String getMissingSkills() { return missingSkills; }
    public void setMissingSkills(String missingSkills) { this.missingSkills = missingSkills; }
    public String getSuggestions() { return suggestions; }
    public void setSuggestions(String suggestions) { this.suggestions = suggestions; }
    public LocalDateTime getAnalyzedAt() { return analyzedAt; }
    public void setAnalyzedAt(LocalDateTime analyzedAt) { this.analyzedAt = analyzedAt; }
}