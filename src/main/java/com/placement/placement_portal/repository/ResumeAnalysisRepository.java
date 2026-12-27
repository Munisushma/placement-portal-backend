package com.placement.placement_portal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.placement.placement_portal.model.ResumeAnalysis;

public interface ResumeAnalysisRepository extends JpaRepository<ResumeAnalysis, Long> {
    Optional<ResumeAnalysis> findByResumeId(Long resumeId);
}