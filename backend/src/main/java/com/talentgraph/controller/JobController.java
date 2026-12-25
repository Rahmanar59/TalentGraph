package com.talentgraph.controller;
import com.talentgraph.model.Job; import com.talentgraph.repo.JobRepository;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/jobs")
public class JobController {
 private final JobRepository jobs; public JobController(JobRepository j){jobs=j;}
 record JobRequest(String title,String company,String description,String requiredSkills,String location,String experience,Long recruiterId){}
 @GetMapping public List<Job> all(){return jobs.findAll();}
 @PostMapping public ResponseEntity<?> create(@RequestBody JobRequest r){
  if(r.title()==null||r.company()==null||r.requiredSkills()==null)return ResponseEntity.badRequest().body(Map.of("error","Title, company and required skills are required."));
  Job j=new Job();j.setTitle(r.title());j.setCompany(r.company());j.setDescription(r.description());j.setRequiredSkills(r.requiredSkills());j.setLocation(r.location());j.setExperience(r.experience());j.setRecruiterId(r.recruiterId());
  return ResponseEntity.ok(jobs.save(j));
 }
 @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Long id){if(!jobs.existsById(id))return ResponseEntity.notFound().build();jobs.deleteById(id);return ResponseEntity.noContent().build();}
}
