Placement Portal: Backend

An AI-powered placement management system for a college. Students browse drives, apply and get AI feedback on their resume. Companies post drives and shortlist applicants. The placement officer adds companies and sees overall numbers.

Frontend repository: https://github.com/Munisushma/placement-portal-frontend

Features
Three roles with JWT login: Student, Company, Admin (placement officer)
Students: register, browse open drives, apply, track application status, upload a resume (.docx or .pdf)
AI Resume Analyzer: extracts the resume text and asks the Gemini API for a score out of 100, missing skills and improvement suggestions
Companies: post drives, view applicants for their own drives, set each applicant to Shortlisted, Selected or Rejected
Admin: create company accounts, see counts of students, drives and applications
Role-based access control: every endpoint is restricted to the roles that need it, and companies can only see their own drives and applicants
Tech stack

Java 21, Spring Boot 3, Spring Security, JWT (JJWT), Spring Data JPA / Hibernate, MySQL, BCrypt, Bean Validation, Swagger (springdoc OpenAPI), Apache POI and PDFBox (resume text extraction), Google Gemini API.

Architecture

Controller -> Service -> Repository -> MySQL, with DTOs for every request and response so entities and password hashes are never exposed.

Tables: students, companies, admins, drives, applications (links students and drives), resumes, resume_analysis.

Run locally

Requirements: Java 21, MySQL 8, and the frontend (see its repository) if you want the UI.

Create the database:
sql
CREATE DATABASE placement_portal_db;

Tables are created automatically on first start.

Set environment variables (PowerShell example):
powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your-mysql-password"
$env:JWT_SECRET="a-long-random-string-of-at-least-32-characters"
$env:GEMINI_API_KEY="your-gemini-key"
$env:GEMINI_MODEL="a-current-gemini-flash-model"
Variable	Purpose
DB_USERNAME, DB_PASSWORD	MySQL login
JWT_SECRET	Signs login tokens (32+ characters)
GEMINI_API_KEY	Key from Google AI Studio
GEMINI_MODEL	Gemini model name (names change over time, so check the docs)
CORS_ORIGIN	Frontend address, default http://localhost:5173
Start the app:
powershell
./mvnw spring-boot:run
Open Swagger: http://localhost:8080/swagger-ui/index.html
Creating the first admin

There is deliberately no public admin registration. Insert one admin row with a BCrypt-hashed password:

sql
INSERT INTO admins (name, email, password)
VALUES ('Admin', 'admin@example.com', '<bcrypt hash of your password>');
API overview
Role	Endpoint	Purpose
Public	POST /api/students/register, POST /api/students/login	Student sign up and login
Public	POST /api/companies/login, POST /api/admins/login	Company and admin login
Admin	POST /api/companies, GET /api/companies, GET /api/admin/stats	Manage companies, overview counts
Company	POST /api/drives, GET /api/drives/mine	Post and list own drives
Company	GET /api/drives/{id}/applicants, PATCH /api/applications/{id}/status	Review and update applicants
Student	GET /api/drives, POST /api/applications, GET /api/applications/my	Browse, apply, track
Student	POST /api/resumes, POST /api/resumes/analyze	Upload resume, AI analysis

Login endpoints return a JWT. Send it as Authorization: Bearer <token>.

Security notes
Passwords are hashed with BCrypt.
Stateless JWT authentication; the token carries the user's role and expires after 24 hours.
Secrets are read from environment variables and are not committed.
Known limitations and next steps
Drive eligibility (minimum CGPA, branches) is stored but not yet enforced when applying
Resumes are saved on the local disk; a production version should use cloud storage
No email notifications or interview scheduling yet
Automated tests still to be added
