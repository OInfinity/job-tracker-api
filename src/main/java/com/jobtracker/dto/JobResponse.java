package com.jobtracker.dto;

import com.jobtracker.model.Job;
import com.jobtracker.model.JobStatus;

import java.time.LocalDateTime;

public class JobResponse {

    private Long id;
    private String companyName;
    private String positionTitle;
    private JobStatus status;
    private LocalDateTime appliedDate;
    private String notes;

    public JobResponse() {
    }

    public JobResponse(Long id, String companyName, String positionTitle, JobStatus status,
                       LocalDateTime appliedDate, String notes) {
        this.id = id;
        this.companyName = companyName;
        this.positionTitle = positionTitle;
        this.status = status;
        this.appliedDate = appliedDate;
        this.notes = notes;
    }

    public static JobResponse from(Job job) {
        return new JobResponse(
                job.getId(),
                job.getCompanyName(),
                job.getPositionTitle(),
                job.getStatus(),
                job.getAppliedDate(),
                job.getNotes()
        );
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getPositionTitle() {
        return positionTitle;
    }

    public void setPositionTitle(String positionTitle) {
        this.positionTitle = positionTitle;
    }

    public JobStatus getStatus() {
        return status;
    }

    public void setStatus(JobStatus status) {
        this.status = status;
    }

    public LocalDateTime getAppliedDate() {
        return appliedDate;
    }

    public void setAppliedDate(LocalDateTime appliedDate) {
        this.appliedDate = appliedDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
