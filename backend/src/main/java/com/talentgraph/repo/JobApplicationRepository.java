package com.talentgraph.repo;

import com.talentgraph.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByStudentId(Long studentId);

    List<JobApplication> findByRecruiterId(Long recruiterId);

    List<JobApplication> findByJobId(Long jobId);

    Optional<JobApplication> findByJobIdAndStudentId(Long jobId, Long studentId);
}