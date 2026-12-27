package com.placement.placement_portal.model;
import jakarta.persistence.*;
import  jakarta.validation.constraints.*;
import java.util.List;
 @Entity
    @Table(name="students")
public class Student {
   
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotBlank(message = "name is required")
     private String name;
    @Email(message = "email is required")
    @Column(unique =true ,nullable = false)
    private String email;
     @NotBlank(message = "password is required")
     private String password;
     private String department;
     private Double cgpa;
     private String phone;
     private Integer year;
     @OneToMany(mappedBy = "student")
     private List<Application> applications;
     @OneToOne(mappedBy = "student")
      private Resume resume;
     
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
     public String getDepartment(){
        return department;
     }
     public void setDepartment(String department){
        this.department =  department;
     }
     public Double getCgpa(){
        return cgpa;
     }
     public void setCgpa(Double cgpa){
        this.cgpa = cgpa;
     }
     public String getPhone(){
        return phone;
     }
     public void setPhone(String phone){
        this.phone = phone;
     }
     public Integer getYear(){
        return year;
     }
     public void  setYear(Integer year){
        this.year = year;
     }
     public List<Application> getApplications(){
    return applications;
}
public void setApplications(List<Application> applications){
    this.applications = applications;
}
public Resume getResume(){
   return resume;
}
public void setResume(Resume resume){
   this.resume = resume;
}

}