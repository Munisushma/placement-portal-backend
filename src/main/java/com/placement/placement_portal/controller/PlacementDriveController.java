package com.placement.placement_portal.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.placement.placement_portal.dto.DriveCreateRequest;
import com.placement.placement_portal.dto.DriveResponse;
import com.placement.placement_portal.service.PlacementDriveService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/drives")
public class PlacementDriveController {

    private final PlacementDriveService placementDriveService;

    public PlacementDriveController(PlacementDriveService placementDriveService) {
        this.placementDriveService = placementDriveService;
    }

    @PostMapping
    public ResponseEntity<DriveResponse> createDrive(@Valid @RequestBody DriveCreateRequest request) {
        return ResponseEntity.ok(placementDriveService.createDrive(request));
    }
}