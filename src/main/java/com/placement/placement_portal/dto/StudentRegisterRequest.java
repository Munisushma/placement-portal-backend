package com.placement.placement_portal.dto;

import jakarta.validation.constraints.*;

public class StudentRegisterRequest {
    @NotBlank(message = "name is required")
     private String name;
     @NotBlank(message = "Email is required")
     @Email(message = "Enter a valid email")
     private String email;
     @NotBlank(message = "Password is required")
     private String password;
     private String department;
     public String getName(){
        return name;
     }
     public void setName(String name){
        this.name = name;
     }
     public String getEmail(){
        return email;
     }
     public void setEmail(String email){
        this.email=email;
     }
     public String getPassword(){
        return password;
     }
     public void setPassword(String password){
        this.password = password;
     }
     public String getDepartment(){
        return department;
     }
     public void setDepartment(String department){
        this.department = department;
     }
}
