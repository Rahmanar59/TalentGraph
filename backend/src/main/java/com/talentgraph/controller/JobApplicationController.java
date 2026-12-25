package com.talentgraph.controller;

import com.talentgraph.model.*;
import com.talentgraph.repo.*;
import com.talentgraph.service.NotificationService;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "http://localhost:5173")
public class JobApplicationController {

    private final JobApplicationRepository applications;
    private final JobRepository jobs;
    private final UserRepository users;
    private final NotificationService notificationService;

    public JobApplicationController(
            JobApplicationRepository applications,
            JobRepository jobs,
            UserRepository users,
            NotificationService notificationService) {

        this.applications = applications;
        this.jobs = jobs;
        this.users = users;
        this.notificationService = notificationService;
    }

    // Student applies for a job
    @PostMapping
    public ResponseEntity<?> apply(@RequestBody Map<String, Long> data) {

        Long jobId = data.get("jobId");
        Long studentId = data.get("studentId");

        if (jobId == null || studentId == null)
            return ResponseEntity.badRequest().body(Map.of("error", "Missing details"));

        Optional<Job> job = jobs.findById(jobId);
        Optional<User> student = users.findById(studentId);

        if (job.isEmpty() || student.isEmpty())
            return ResponseEntity.badRequest().body(Map.of("error", "Job or student not found"));

        if (!"STUDENT".equals(student.get().getRole()))
            return ResponseEntity.status(403).body(Map.of("error", "Only students can apply"));

        if (applications.findByJobIdAndStudentId(jobId, studentId).isPresent())
            return ResponseEntity.badRequest().body(Map.of("error", "Already applied"));

        JobApplication application = new JobApplication();
        application.setJobId(jobId);
        application.setStudentId(studentId);
        application.setRecruiterId(job.get().getRecruiterId());
        application.setStatus("APPLIED");

        JobApplication saved = applications.save(application);

        if (job.get().getRecruiterId() != null) {
            notificationService.send(
                job.get().getRecruiterId(),
                "New job application",
                student.get().getName() + " applied for " + job.get().getTitle(),
                "APPLICATION"
            );
        }

        return ResponseEntity.ok(saved);
    }

    // Student views applications
    @GetMapping("/student/{id}")
    public List<JobApplication> studentApplications(@PathVariable Long id) {
        return applications.findByStudentId(id);
    }

    // Recruiter views applications
    @GetMapping("/recruiter/{id}")
    public List<JobApplication> recruiterApplications(@PathVariable Long id) {
        return applications.findByRecruiterId(id);
    }

    // Recruiter reviews an application
    @PutMapping("/{id}/review")
    public ResponseEntity<?> review(
            @PathVariable Long id,
            @RequestBody Map<String, String> data) {

        Optional<JobApplication> result = applications.findById(id);
        if (result.isEmpty()) return ResponseEntity.notFound().build();

        String status = data.get("status");

        if (!List.of("UNDER_REVIEW", "APPROVED", "REJECTED").contains(status))
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid status"));

        JobApplication application = result.get();
        application.setStatus(status);

        JobApplication saved = applications.save(application);

        notificationService.send(
            application.getStudentId(),
            "Application update",
            "Your application status has changed to: " + status,
            "APPLICATION_UPDATE"
        );

        return ResponseEntity.ok(saved);
    }

    // Recruiter schedules an interview
    @PutMapping("/{id}/interview")
    public ResponseEntity<?> scheduleInterview(
            @PathVariable Long id,
            @RequestBody Map<String, String> data) {

        Optional<JobApplication> result = applications.findById(id);
        if (result.isEmpty()) return ResponseEntity.notFound().build();

        try {
            JobApplication application = result.get();

            application.setInterviewDate(
                LocalDateTime.parse(data.get("interviewDate"))
            );
            application.setInterviewMode(data.get("interviewMode"));
            application.setInterviewLocation(data.get("interviewLocation"));
            application.setRecruiterMessage(data.get("message"));
            application.setStatus("INTERVIEW_INVITED");

            JobApplication saved = applications.save(application);

            notificationService.send(
                application.getStudentId(),
                "Interview invitation",
                "You have received an interview invitation. Date: "
                    + application.getInterviewDate()
                    + ". Mode: " + application.getInterviewMode()
                    + ". Details: " + application.getRecruiterMessage(),
                "INTERVIEW"
            );

            return ResponseEntity.ok(saved);

        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(Map.of("error", "Invalid interview details. Use date format yyyy-MM-ddTHH:mm"));
        }
    }

    // Student accepts or declines interview
    @PutMapping("/{id}/interview-response")
    public ResponseEntity<?> interviewResponse(
            @PathVariable Long id,
            @RequestBody Map<String, String> data) {

        Optional<JobApplication> result = applications.findById(id);
        if (result.isEmpty()) return ResponseEntity.notFound().build();

        String response = data.get("response");

        if (!List.of("ACCEPTED", "DECLINED").contains(response))
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid response"));

        JobApplication application = result.get();
        application.setStudentResponse(response);

        application.setStatus(
            response.equals("ACCEPTED")
                ? "INTERVIEW_CONFIRMED"
                : "INTERVIEW_DECLINED"
        );

        JobApplication saved = applications.save(application);

        if (application.getRecruiterId() != null) {
            notificationService.send(
                application.getRecruiterId(),
                "Interview response received",
                "A student has " + response.toLowerCase() + " the interview invitation.",
                "INTERVIEW_RESPONSE"
            );
        }

        return ResponseEntity.ok(saved);
    }

    // Recruiter makes final selection decision
    @PutMapping("/{id}/final-decision")
    public ResponseEntity<?> finalDecision(
            @PathVariable Long id,
            @RequestBody Map<String, String> data) {

        Optional<JobApplication> result = applications.findById(id);
        if (result.isEmpty()) return ResponseEntity.notFound().build();

        String decision = data.get("status");

        if (!List.of("SELECTED", "NOT_SELECTED").contains(decision))
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid final decision"));

        JobApplication application = result.get();
        application.setStatus(decision);

        JobApplication saved = applications.save(application);

        notificationService.send(
            application.getStudentId(),
            "Final recruitment decision",
            decision.equals("SELECTED")
                ? "Congratulations! You have been selected."
                : "Your application process has concluded. You were not selected this time.",
            "FINAL_DECISION"
        );

        return ResponseEntity.ok(saved);
    }
}