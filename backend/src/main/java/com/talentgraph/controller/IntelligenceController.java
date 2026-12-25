package com.talentgraph.controller;
import com.talentgraph.model.*; import com.talentgraph.repo.*;
import org.springframework.web.bind.annotation.*; import java.util.*; import java.util.stream.*;
@RestController @RequestMapping("/api/intelligence")
public class IntelligenceController {
 private final UserRepository users; private final JobRepository jobs;
 public IntelligenceController(UserRepository u,JobRepository j){users=u;jobs=j;}
 private Set<String> tokens(String s){if(s==null)return Set.of();return Arrays.stream(s.toLowerCase().split("[,;|\\n]")).map(String::trim).filter(x->!x.isBlank()).collect(Collectors.toCollection(LinkedHashSet::new));}
 @GetMapping("/matches/{userId}") public List<Map<String,Object>> matches(@PathVariable Long userId){
  User u=users.findById(userId).orElseThrow(); Set<String> mine=tokens(u.getSkills());
  return jobs.findAll().stream().map(j->{Set<String> req=tokens(j.getRequiredSkills());Set<String> matched=req.stream().filter(mine::contains).collect(Collectors.toCollection(LinkedHashSet::new));Set<String> missing=req.stream().filter(x->!mine.contains(x)).collect(Collectors.toCollection(LinkedHashSet::new));double score=req.isEmpty()?0:Math.round(matched.size()*1000.0/req.size())/10.0;
   Map<String,Object> m=new LinkedHashMap<>();m.put("job",j);m.put("score",score);m.put("matchingSkills",matched);m.put("missingSkills",missing);return m;}).sorted((a,b)->Double.compare((Double)b.get("score"),(Double)a.get("score"))).toList();
 }
 @GetMapping("/careers/{userId}") public List<Map<String,String>> careers(@PathVariable Long userId){
  User u=users.findById(userId).orElseThrow();Set<String>s=tokens(u.getSkills());List<Map<String,String>> out=new ArrayList<>();
  Map<String,List<String>> paths=new LinkedHashMap<>();paths.put("Java Developer",List.of("java","spring boot","sql","git"));paths.put("Full Stack Developer",List.of("html","css","javascript","react","node.js"));paths.put("Python Developer",List.of("python","sql","git","rest api"));paths.put("Data Analyst",List.of("python","sql","excel","power bi"));paths.put("Cybersecurity Analyst",List.of("networking","linux","security","python"));
  paths.forEach((role,needed)->{long count=needed.stream().filter(s::contains).count();out.add(Map.of("role",role,"readiness",Math.round(count*100.0/needed.size())+"%","reason",count+" of "+needed.size()+" suggested skills currently match."));});
  return out.stream().sorted((a,b)->Integer.compare(Integer.parseInt(b.get("readiness").replace("%","")),Integer.parseInt(a.get("readiness").replace("%","")))).toList();
 }
 @GetMapping("/dashboard/{userId}") public Map<String,Object> dashboard(@PathVariable Long userId){
  User u=users.findById(userId).orElseThrow();return Map.of("totalJobs",jobs.count(),"skillCount",tokens(u.getSkills()).size(),"role",u.getRole(),"name",u.getName());
 }
}
