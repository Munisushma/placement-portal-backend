package com.placement.placement_portal.service;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.extractor.XWPFWordExtractor;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

@Component
public class ResumeTextExtractor {

    public String extractText(Path filePath) throws IOException {
        String name = filePath.getFileName().toString().toLowerCase();

        if (name.endsWith(".docx")) {
            try (InputStream in = Files.newInputStream(filePath);
                 XWPFDocument doc = new XWPFDocument(in);
                 XWPFWordExtractor extractor = new XWPFWordExtractor(doc)) {
                return extractor.getText();
            }
        }

        if (name.endsWith(".pdf")) {
            try (PDDocument doc = Loader.loadPDF(Files.readAllBytes(filePath))) {
                return new PDFTextStripper().getText(doc);
            }
        }

        throw new RuntimeException("Unsupported file type. Please upload a .docx or .pdf");
    }
}