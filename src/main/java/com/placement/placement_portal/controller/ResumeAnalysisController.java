package com.placement.placement_portal.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.placement.placement_portal.dto.ResumeAnalysisResponse;
import com.placement.placement_portal.service.ResumeAnalysisService;

@RestController
@RequestMapping("/api/resumes")
public class ResumeAnalysisController {

    private final ResumeAnalysisService resumeAnalysisService;

    public ResumeAnalysisController(ResumeAnalysisService resumeAnalysisService) {
        this.resumeAnalysisService = resumeAnalysisService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<ResumeAnalysisResponse> analyze() throws Exception {
        return ResponseEntity.ok(resumeAnalysisService.analyze());
    }
}