package com.placement.placement_portal.dto;

public class CompanyResponse {
    private Long id;
    private String name;
    private String email;
    private String website;
    private String description;
    public Long getId(){
        return id;
    }
     public void setId(Long id){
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
        this.description =  description;
     }
}
