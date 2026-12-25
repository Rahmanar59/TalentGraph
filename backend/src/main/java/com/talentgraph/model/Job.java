package com.talentgraph.model;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="jobs")
public class Job {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String title;
 @Column(nullable=false) private String company;
 @Column(length=5000) private String description;
 @Column(length=2000) private String requiredSkills;
 private String location; private String experience;
 private Long recruiterId; private Instant createdAt=Instant.now();
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getCompany(){return company;} public void setCompany(String v){company=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getRequiredSkills(){return requiredSkills;} public void setRequiredSkills(String v){requiredSkills=v;}
 public String getLocation(){return location;} public void setLocation(String v){location=v;}
 public String getExperience(){return experience;} public void setExperience(String v){experience=v;}
 public Long getRecruiterId(){return recruiterId;} public void setRecruiterId(Long v){recruiterId=v;}
 public Instant getCreatedAt(){return createdAt;}
}
