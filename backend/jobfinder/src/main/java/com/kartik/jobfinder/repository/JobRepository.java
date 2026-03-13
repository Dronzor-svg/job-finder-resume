package com.kartik.jobfinder.repository;

import com.kartik.jobfinder.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
}