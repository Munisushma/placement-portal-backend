package com.placement.placement_portal.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.placement.placement_portal.dto.CompanyCreateRequest;
import com.placement.placement_portal.dto.CompanyResponse;
import com.placement.placement_portal.dto.CompanyLoginRequest;
import com.placement.placement_portal.service.CompanyService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/companies")

public class CompanyController {

    private final CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @PostMapping
    public ResponseEntity<CompanyResponse> createCompany(@Valid @RequestBody CompanyCreateRequest request) {
        CompanyResponse response = companyService.createCompany(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody CompanyLoginRequest request) {
        String token = companyService.login(request.getEmail(), request.getPassword());
        return ResponseEntity.ok(token);
    }
    @GetMapping
public ResponseEntity<List<CompanyResponse>> listCompanies() {
    return ResponseEntity.ok(companyService.listCompanies());
}
}