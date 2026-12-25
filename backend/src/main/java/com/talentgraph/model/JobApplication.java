package com.talentgraph.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "job_applications")
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long jobId;

    @Column(nullable = false)
    private Long studentId;

    @Column(nullable = false)
    private Long recruiterId;

    private String status = "APPLIED";

    private String recruiterMessage;

    private LocalDateTime interviewDate;

    private String interviewMode;

    private String interviewLocation;

    private String studentResponse;

    private Instant appliedAt = Instant.now();

    public Long getId() { return id; }
    public Long getJobId() { return jobId; }
    public void setJobId(Long v) { jobId = v; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long v) { studentId = v; }

    public Long getRecruiterId() { return recruiterId; }
    public void setRecruiterId(Long v) { recruiterId = v; }

    public String getStatus() { return status; }
    public void setStatus(String v) { status = v; }

    public String getRecruiterMessage() { return recruiterMessage; }
    public void setRecruiterMessage(String v) { recruiterMessage = v; }

    public LocalDateTime getInterviewDate() { return interviewDate; }
    public void setInterviewDate(LocalDateTime v) { interviewDate = v; }

    public String getInterviewMode() { return interviewMode; }
    public void setInterviewMode(String v) { interviewMode = v; }

    public String getInterviewLocation() { return interviewLocation; }
    public void setInterviewLocation(String v) { interviewLocation = v; }

    public String getStudentResponse() { return studentResponse; }
    public void setStudentResponse(String v) { studentResponse = v; }

    public Instant getAppliedAt() { return appliedAt; }
}