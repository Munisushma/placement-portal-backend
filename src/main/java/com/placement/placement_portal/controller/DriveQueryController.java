package com.placement.placement_portal.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.placement.placement_portal.dto.ApplicationResponse;
import com.placement.placement_portal.dto.DriveResponse;
import com.placement.placement_portal.service.ApplicationService;
import com.placement.placement_portal.service.PlacementDriveService;

@RestController
@RequestMapping("/api/drives")
public class DriveQueryController {

    private final PlacementDriveService placementDriveService;
    private final ApplicationService applicationService;

    public DriveQueryController(PlacementDriveService placementDriveService,
                                ApplicationService applicationService) {
        this.placementDriveService = placementDriveService;
        this.applicationService = applicationService;
    }

    @GetMapping
    public ResponseEntity<List<DriveResponse>> openDrives() {
        return ResponseEntity.ok(placementDriveService.listOpenDrives());
    }

    @GetMapping("/mine")
    public ResponseEntity<List<DriveResponse>> myDrives() {
        return ResponseEntity.ok(placementDriveService.listMyDrives());
    }

    @GetMapping("/{id}/applicants")
    public ResponseEntity<List<ApplicationResponse>> applicants(@PathVariable Long id) {
        return ResponseEntity.ok(applicationService.listApplicants(id));
    }
}