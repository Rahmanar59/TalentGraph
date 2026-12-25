package com.talentgraph.repo;
import com.talentgraph.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
public interface JobRepository extends JpaRepository<Job,Long>{}
