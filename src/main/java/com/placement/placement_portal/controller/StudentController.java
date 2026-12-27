package com.placement.placement_portal.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.placement.placement_portal.dto.StudentRegisterRequest;
import com.placement.placement_portal.dto.StudentResponse;
import com.placement.placement_portal.service.StudentService;
import com.placement.placement_portal.dto.StudentLoginRequest;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }
    @PostMapping("/register")
    public ResponseEntity<StudentResponse> register(@Valid @RequestBody StudentRegisterRequest request){
 StudentResponse response = studentService.register(request);
        return ResponseEntity.ok(response);
    }
    @PostMapping("/login")
public ResponseEntity<String> login(@Valid @RequestBody StudentLoginRequest request) {
    String token = studentService.login(request.getEmail(), request.getPassword());
    return ResponseEntity.ok(token);
}
}
