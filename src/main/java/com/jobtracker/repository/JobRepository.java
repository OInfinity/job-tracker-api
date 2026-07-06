package com.jobtracker.repository;

import com.jobtracker.model.Job;
import com.jobtracker.model.JobStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findAllByUserId(Long userId);

    Optional<Job> findByIdAndUserId(Long id, Long userId);

    List<Job> findByStatusAndUserId(JobStatus status, Long userId);
}
