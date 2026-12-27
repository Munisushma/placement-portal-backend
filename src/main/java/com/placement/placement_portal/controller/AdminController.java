package com.placement.placement_portal.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.placement.placement_portal.dto.AdminLoginRequest;
import com.placement.placement_portal.service.AdminService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admins")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody AdminLoginRequest request) {
        String token = adminService.login(request.getEmail(), request.getPassword());
        return ResponseEntity.ok(token);
    }
}