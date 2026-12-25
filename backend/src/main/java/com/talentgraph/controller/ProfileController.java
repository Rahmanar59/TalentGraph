package com.talentgraph.controller;
import com.talentgraph.model.User; import com.talentgraph.repo.UserRepository;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/profile")
public class ProfileController {
 private final UserRepository users; public ProfileController(UserRepository u){users=u;}
 record ProfileUpdate(String college,String degree,String branch,Integer graduationYear,Double cgpa,String skills){}
 @GetMapping("/{id}") public ResponseEntity<?> get(@PathVariable Long id){return users.findById(id).<ResponseEntity<?>>map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
 @PutMapping("/{id}") public ResponseEntity<?> update(@PathVariable Long id,@RequestBody ProfileUpdate p){
  return users.findById(id).map(u->{u.setCollege(p.college());u.setDegree(p.degree());u.setBranch(p.branch());u.setGraduationYear(p.graduationYear());u.setCgpa(p.cgpa());u.setSkills(p.skills());return ResponseEntity.ok(users.save(u));}).orElseGet(()->ResponseEntity.notFound().build());
 }
}
