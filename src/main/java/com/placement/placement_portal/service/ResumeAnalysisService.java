package com.placement.placement_portal.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.placement.placement_portal.dto.ResumeAnalysisResponse;
import com.placement.placement_portal.model.Resume;
import com.placement.placement_portal.model.ResumeAnalysis;
import com.placement.placement_portal.model.Student;
import com.placement.placement_portal.repository.ResumeAnalysisRepository;
import com.placement.placement_portal.repository.ResumeRepository;
import com.placement.placement_portal.repository.StudentRepository;

import java.nio.file.Paths;
import java.time.LocalDateTime;

@Service
public class ResumeAnalysisService {

    private final StudentRepository studentRepository;
    private final ResumeRepository resumeRepository;
    private final ResumeAnalysisRepository resumeAnalysisRepository;
    private final ResumeTextExtractor textExtractor;
    private final AiClient aiClient;
    private final ObjectMapper mapper = new ObjectMapper();

    public ResumeAnalysisService(StudentRepository studentRepository,
                                  ResumeRepository resumeRepository,
                                  ResumeAnalysisRepository resumeAnalysisRepository,
                                  ResumeTextExtractor textExtractor,
                                  AiClient aiClient) {
        this.studentRepository = studentRepository;
        this.resumeRepository = resumeRepository;
        this.resumeAnalysisRepository = resumeAnalysisRepository;
        this.textExtractor = textExtractor;
        this.aiClient = aiClient;
    }

    public ResumeAnalysisResponse analyze() throws Exception {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Resume resume = resumeRepository.findByStudentId(student.getId())
                .orElseThrow(() -> new RuntimeException("Upload a resume first"));

        String text = textExtractor.extractText(Paths.get(resume.getFileUrl()));
        if (text.length() > 8000) {
            text = text.substring(0, 8000);
        }

        String prompt = "You are a placement mentor reviewing a student's resume for software roles. "
                + "Reply with ONLY a JSON object, no markdown, in exactly this shape: "
                + "{\"score\": <integer 0-100>, \"missingSkills\": \"<comma separated skills the resume lacks>\", "
                + "\"suggestions\": \"<3 to 5 short, specific improvements>\"}.\n\nResume:\n" + text;

        String raw = aiClient.ask(prompt).trim();
        raw = raw.replace("```json", "").replace("```", "").trim();

        JsonNode json = mapper.readTree(raw);

        ResumeAnalysis analysis = resumeAnalysisRepository.findByResumeId(resume.getId())
                .orElse(new ResumeAnalysis());

        analysis.setResume(resume);
        analysis.setScore(json.path("score").asInt());
        analysis.setMissingSkills(json.path("missingSkills").asText());
        analysis.setSuggestions(json.path("suggestions").asText());
        analysis.setAnalyzedAt(LocalDateTime.now());

        ResumeAnalysis saved = resumeAnalysisRepository.save(analysis);

        ResumeAnalysisResponse response = new ResumeAnalysisResponse();
        response.setScore(saved.getScore());
        response.setMissingSkills(saved.getMissingSkills());
        response.setSuggestions(saved.getSuggestions());
        response.setAnalyzedAt(saved.getAnalyzedAt());

        return response;
    }
}