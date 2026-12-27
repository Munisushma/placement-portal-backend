package com.placement.placement_portal.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.placement.placement_portal.dto.ApplicationCreateRequest;
import com.placement.placement_portal.dto.ApplicationResponse;
import com.placement.placement_portal.dto.StatusUpdateRequest;
import com.placement.placement_portal.service.ApplicationService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping
    public ResponseEntity<ApplicationResponse> apply(@Valid @RequestBody ApplicationCreateRequest request) {
        return ResponseEntity.ok(applicationService.apply(request));
    }
    @GetMapping("/my")
public ResponseEntity<List<ApplicationResponse>> myApplications() {
    return ResponseEntity.ok(applicationService.listMyApplications());
}

@PatchMapping("/{id}/status")
public ResponseEntity<ApplicationResponse> updateStatus(@PathVariable Long id,
                                                        @Valid @RequestBody StatusUpdateRequest request) {
    return ResponseEntity.ok(applicationService.updateStatus(id, request.getStatus()));
}
}