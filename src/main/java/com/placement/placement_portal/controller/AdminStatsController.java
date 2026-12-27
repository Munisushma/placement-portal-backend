package com.placement.placement_portal.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.placement.placement_portal.repository.ApplicationRepository;
import com.placement.placement_portal.repository.PlacementDriveRepository;
import com.placement.placement_portal.repository.StudentRepository;

@RestController
@RequestMapping("/api/admin")
public class AdminStatsController {

    private final StudentRepository studentRepository;
    private final PlacementDriveRepository placementDriveRepository;
    private final ApplicationRepository applicationRepository;

    public AdminStatsController(StudentRepository studentRepository,
                                PlacementDriveRepository placementDriveRepository,
                                ApplicationRepository applicationRepository) {
        this.studentRepository = studentRepository;
        this.placementDriveRepository = placementDriveRepository;
        this.applicationRepository = applicationRepository;
    }

    @GetMapping("/stats")
    public Map<String, Long> stats() {
        Map<String, Long> result = new LinkedHashMap<>();
        result.put("students", studentRepository.count());
        result.put("drives", placementDriveRepository.count());
        result.put("applications", applicationRepository.count());
        return result;
    }
}