package com.talentgraph.model;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="users")
public class User {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false, unique=true) private String email;
 @Column(nullable=false) private String passwordHash;
 @Column(nullable=false) private String role;
 private String college; private String degree; private String branch; private Integer graduationYear;
 private Double cgpa; private String skills;
 private Instant createdAt=Instant.now();
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPasswordHash(){return passwordHash;} public void setPasswordHash(String v){passwordHash=v;}
 public String getRole(){return role;} public void setRole(String v){role=v;}
 public String getCollege(){return college;} public void setCollege(String v){college=v;}
 public String getDegree(){return degree;} public void setDegree(String v){degree=v;}
 public String getBranch(){return branch;} public void setBranch(String v){branch=v;}
 public Integer getGraduationYear(){return graduationYear;} public void setGraduationYear(Integer v){graduationYear=v;}
 public Double getCgpa(){return cgpa;} public void setCgpa(Double v){cgpa=v;}
 public String getSkills(){return skills;} public void setSkills(String v){skills=v;}
 public Instant getCreatedAt(){return createdAt;}
}
