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

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class JobService {
    @Autowired
    private  JobRepository jobRepository;     //link to repository
    public Job addJob(Job job){       //method
        return jobRepository.save(job);
    }
    public List<JobResponseDTO> getAllJobs() {

        List<Job> jobs = jobRepository.findAll();

        List<JobResponseDTO> responseList = new ArrayList<>();

        for (Job job : jobs) {
            responseList.add(convertToDTO(job));
        }

        return responseList;
    }
    public Optional<JobResponseDTO> getJobById(Integer id) {

        Optional<Job> job = jobRepository.findById(id);

        if (job.isPresent()) {
            return Optional.of(convertToDTO(job.get()));
        }

        return Optional.empty();
    }
    public void deleteJob(Integer id){
        jobRepository.deleteById(id);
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
    public JobResponseDTO convertToDTO(Job job) {

        JobResponseDTO dto = new JobResponseDTO();

        dto.setId(job.getId());
        dto.setTitle(job.getTitle());
        dto.setCompany(job.getCompany());
        dto.setSalary(job.getSalary());
        dto.setLocation(job.getLocation());

        return dto;
    }
    public Optional<JobResponseDTO> updateJob(Integer id, JobDTO jobDTO) {

        Optional<Job> optionalJob = jobRepository.findById(id);

        if (optionalJob.isPresent()) {

            Job job = optionalJob.get();

            job.setTitle(jobDTO.getTitle());
            job.setCompany(jobDTO.getCompany());
            job.setSalary(jobDTO.getSalary());
            job.setLocation(jobDTO.getLocation());

            Job updatedJob = jobRepository.save(job);

            return Optional.of(convertToDTO(updatedJob));
        }

        return Optional.empty();
    }

}
