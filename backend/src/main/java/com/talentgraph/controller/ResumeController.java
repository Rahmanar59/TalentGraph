package com.talentgraph.controller;
import org.apache.pdfbox.Loader; import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import org.springframework.web.multipart.MultipartFile;
import java.util.*; import java.io.IOException;
@RestController @RequestMapping("/api/resumes")
public class ResumeController {
 @PostMapping("/analyze") public ResponseEntity<?> analyze(@RequestParam("file") MultipartFile file) throws IOException {
  if(file.isEmpty()||!file.getOriginalFilename().toLowerCase().endsWith(".pdf"))return ResponseEntity.badRequest().body(Map.of("error","Upload a non-empty PDF file."));
  if(file.getSize()>5*1024*1024)return ResponseEntity.badRequest().body(Map.of("error","PDF must be 5 MB or smaller."));
  try(var doc=Loader.loadPDF(file.getBytes())){
   String body=new PDFTextStripper().getText(doc);String lower=body.toLowerCase();
   List<String> dictionary=List.of("java","python","javascript","react","node.js","spring boot","sql","mysql","html","css","c++","c","git","docker","aws","linux","machine learning","data analysis");
   List<String> found=dictionary.stream().filter(k->lower.matches("(?s).*\\b"+java.util.regex.Pattern.quote(k)+"\\b.*")).toList();
   return ResponseEntity.ok(Map.of("fileName",file.getOriginalFilename(),"charactersExtracted",body.length(),"extractedSkills",found,"preview",body.substring(0,Math.min(1200,body.length())),"suggestion",found.isEmpty()?"No known skills were detected. Review the extracted text and add skills manually.":"Review the detected skills before saving them to your profile."));
  }
 }
}
