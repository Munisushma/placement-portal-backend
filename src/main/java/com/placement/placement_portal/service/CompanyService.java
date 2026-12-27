package com.placement.placement_portal.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.placement.placement_portal.dto.CompanyCreateRequest;
import com.placement.placement_portal.dto.CompanyResponse;
import com.placement.placement_portal.model.Company;
import com.placement.placement_portal.repository.CompanyRepository;
import com.placement.placement_portal.security.JwtUtil;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    public List<CompanyResponse> listCompanies() {
    return companyRepository.findAll().stream().map(c -> {
        CompanyResponse r = new CompanyResponse();
        r.setId(c.getId());
        r.setName(c.getName());
        r.setEmail(c.getEmail());
        r.setWebsite(c.getWebsite());
        r.setDescription(c.getDescription());
        return r;
    }).toList();
}

    public CompanyService(CompanyRepository companyRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.companyRepository = companyRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public CompanyResponse createCompany(CompanyCreateRequest request) {

        if (companyRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        Company company = new Company();
        company.setName(request.getName());
        company.setEmail(request.getEmail());
        company.setPassword(passwordEncoder.encode(request.getPassword()));
        company.setWebsite(request.getWebsite());
        company.setDescription(request.getDescription());

        Company savedCompany = companyRepository.save(company);

        CompanyResponse response = new CompanyResponse();
        response.setId(savedCompany.getId());
        response.setName(savedCompany.getName());
        response.setEmail(savedCompany.getEmail());
        response.setWebsite(savedCompany.getWebsite());
        response.setDescription(savedCompany.getDescription());

        return response;
    }

    public String login(String email, String rawPassword) {
        Company company = companyRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(rawPassword, company.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

return jwtUtil.generateToken(company.getEmail(), "COMPANY");    }
}