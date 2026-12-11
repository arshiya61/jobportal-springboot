package com.arshiya.jobportal.service;

import com.arshiya.jobportal.dto.JobDTO;
import com.arshiya.jobportal.dto.JobResponseDTO;
import com.arshiya.jobportal.entity.Job;
import com.arshiya.jobportal.repository.JobRepository;
import org.hibernate.sql.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.arshiya.jobportal.entity.Recruiter;
import com.arshiya.jobportal.repository.RecruiterRepository;
import com.arshiya.jobportal.exception.RecruiterNotFoundException;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import com.arshiya.jobportal.exception.JobNotFoundException;
@Service
public class JobService {
    @Autowired
    private  JobRepository jobRepository;     //link to repository
    @Autowired
    private RecruiterRepository recruiterRepository;
    public JobResponseDTO addJob(JobDTO jobDTO) {

        Recruiter recruiter = recruiterRepository
                .findById(jobDTO.getRecruiterId())
                .orElseThrow(() -> new RecruiterNotFoundException(
                        "Recruiter not found with ID: "
                                + jobDTO.getRecruiterId()));

        Job job = new Job();

        job.setTitle(jobDTO.getTitle());
        job.setCompany(jobDTO.getCompany());
        job.setSalary(jobDTO.getSalary());
        job.setLocation(jobDTO.getLocation());

        job.setRecruiter(recruiter);

        Job savedJob = jobRepository.save(job);

        return convertToDTO(savedJob);
    }
    public List<JobResponseDTO> getAllJobs() {

        List<Job> jobs = jobRepository.findAll();

        List<JobResponseDTO> responseList = new ArrayList<>();

        for (Job job : jobs) {
            responseList.add(convertToDTO(job));
        }

        return responseList;
    }
    public JobResponseDTO getJobById(Integer id) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new JobNotFoundException(
                        "Job not found with ID: " + id));

        return convertToDTO(job);
    }
    public void deleteJob(Integer id) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new JobNotFoundException(
                        "Job not found with ID: " + id));

        jobRepository.delete(job);
    }
    public Job updateJob(Integer id, Job updatedJob) {

        Job existingJob = jobRepository.findById(id).orElse(null);

        if (existingJob != null) {
            existingJob.setTitle(updatedJob.getTitle());
            existingJob.setCompany(updatedJob.getCompany());
            existingJob.setSalary(updatedJob.getSalary());
            existingJob.setLocation(updatedJob.getLocation());

            return jobRepository.save(existingJob);
        }

        return null;
    }
    private JobResponseDTO convertToDTO(Job job) {

        JobResponseDTO dto = new JobResponseDTO();

        dto.setId(job.getId());
        dto.setTitle(job.getTitle());
        dto.setCompany(job.getCompany());
        dto.setSalary(job.getSalary());
        dto.setLocation(job.getLocation());

        if (job.getRecruiter() != null) {
            dto.setRecruiterId(job.getRecruiter().getId());
        }

        return dto;
    }
    public JobResponseDTO updateJob(Integer id, JobDTO jobDTO) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new JobNotFoundException(
                        "Job not found with ID: " + id));

        Recruiter recruiter = recruiterRepository
                .findById(jobDTO.getRecruiterId())
                .orElseThrow(() -> new RecruiterNotFoundException(
                        "Recruiter not found with ID: "
                                + jobDTO.getRecruiterId()));

        job.setTitle(jobDTO.getTitle());
        job.setCompany(jobDTO.getCompany());
        job.setSalary(jobDTO.getSalary());
        job.setLocation(jobDTO.getLocation());
        job.setRecruiter(recruiter);

        Job updatedJob = jobRepository.save(job);

        return convertToDTO(updatedJob);
    }
}
