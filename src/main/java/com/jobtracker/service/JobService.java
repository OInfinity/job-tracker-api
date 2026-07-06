package com.jobtracker.service;

import com.jobtracker.dto.JobRequest;
import com.jobtracker.dto.JobResponse;
import com.jobtracker.exception.ApiException;
import com.jobtracker.model.Job;
import com.jobtracker.model.JobStatus;
import com.jobtracker.model.User;
import com.jobtracker.repository.JobRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepository;
    private final CurrentUserService currentUserService;

    public JobService(JobRepository jobRepository, CurrentUserService currentUserService) {
        this.jobRepository = jobRepository;
        this.currentUserService = currentUserService;
    }

    public JobResponse create(JobRequest request) {
        User user = currentUserService.getCurrentUser();

        Job job = new Job();
        applyRequestToJob(job, request);
        job.setUser(user);

        return JobResponse.from(jobRepository.save(job));
    }

    public List<JobResponse> getAll(JobStatus status) {
        User user = currentUserService.getCurrentUser();

        List<Job> jobs = status != null
                ? jobRepository.findByStatusAndUserId(status, user.getId())
                : jobRepository.findAllByUserId(user.getId());

        return jobs.stream().map(JobResponse::from).toList();
    }

    public JobResponse getById(Long id) {
        return JobResponse.from(findJobForUser(id));
    }

    public JobResponse update(Long id, JobRequest request) {
        Job job = findJobForUser(id);
        applyRequestToJob(job, request);
        return JobResponse.from(jobRepository.save(job));
    }

    public void delete(Long id) {
        jobRepository.delete(findJobForUser(id));
    }

    private Job findJobForUser(Long id) {
        User user = currentUserService.getCurrentUser();

        return jobRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ApiException("Job not found", HttpStatus.NOT_FOUND));
    }

    private void applyRequestToJob(Job job, JobRequest request) {
        job.setCompanyName(request.getCompanyName());
        job.setPositionTitle(request.getPositionTitle());
        job.setStatus(request.getStatus());
        job.setAppliedDate(request.getAppliedDate());
        job.setNotes(request.getNotes());
    }
}
