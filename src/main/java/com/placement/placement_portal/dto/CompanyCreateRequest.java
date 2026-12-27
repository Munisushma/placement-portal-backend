package com.placement.placement_portal.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class CompanyCreateRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Enter a valid email")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    private String website;

    private String description;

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
    this.email = email;
}
public String getPassword(){
    return password;
}
public void setPassword(String password){
    this.password = password;
}
public String getWebsite(){
    return website;
}
public void setWebsite(String website){
    this.website = website;
}
public String getDescription(){
    return description;
}
public void setDescription(String description){
    this.description = description;
}
}