package com.talentgraph.controller;
import com.talentgraph.model.User; import com.talentgraph.repo.UserRepository;
import org.springframework.http.*; import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder;
 public AuthController(UserRepository u,PasswordEncoder e){users=u;encoder=e;}
 record RegisterRequest(String name,String email,String password,String role){}
 record LoginRequest(String email,String password){}
 record UserView(Long id,String name,String email,String role,String skills,String college,String degree,String branch,Integer graduationYear,Double cgpa){}
 private UserView view(User u){return new UserView(u.getId(),u.getName(),u.getEmail(),u.getRole(),u.getSkills(),u.getCollege(),u.getDegree(),u.getBranch(),u.getGraduationYear(),u.getCgpa());}
 @PostMapping("/register") public ResponseEntity<?> register(@RequestBody RegisterRequest r){
  if(r.name()==null||r.email()==null||r.password()==null||r.password().length()<8) return ResponseEntity.badRequest().body(Map.of("error","Provide name, email and a password of at least 8 characters."));
  if(users.findByEmail(r.email().trim().toLowerCase()).isPresent()) return ResponseEntity.status(409).body(Map.of("error","Email is already registered."));
  String role=("RECRUITER".equalsIgnoreCase(r.role()))?"RECRUITER":"STUDENT";
  User u=new User();u.setName(r.name().trim());u.setEmail(r.email().trim().toLowerCase());u.setPasswordHash(encoder.encode(r.password()));u.setRole(role);
  return ResponseEntity.ok(view(users.save(u)));
 }
 @PostMapping("/login") public ResponseEntity<?> login(@RequestBody LoginRequest r){
  Optional<User> found=users.findByEmail(r.email()==null?"":r.email().trim().toLowerCase());
  if(found.isEmpty()||!encoder.matches(r.password(),found.get().getPasswordHash())) return ResponseEntity.status(401).body(Map.of("error","Invalid email or password."));
  return ResponseEntity.ok(view(found.get()));
 }
}
