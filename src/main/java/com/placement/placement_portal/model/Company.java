package com.placement.placement_portal.model;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
@Table(name = "companies")
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotBlank(message = "name is required")
    private String name;
    @Email(message = "email is required")
    @Column(unique = true,nullable = false)
    private String email;
    @NotBlank(message = "password is required")
    private String password;
    private String website;
    @Column(columnDefinition = "TEXT")
            private String description;
   
    @OneToMany(mappedBy = "company")
private List<PlacementDrive> drives;
    public long getId(){
        return id;
    }
    public void setId(long id){
        this.id = id;
    }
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
    public List<PlacementDrive> getDrives(){
    return drives;
}
public void setDrives(List<PlacementDrive> drives){
    this.drives = drives;
}
}
