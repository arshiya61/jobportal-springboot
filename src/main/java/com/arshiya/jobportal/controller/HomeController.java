package com.arshiya.jobportal.controller;

import com.arshiya.jobportal.dto.JobDTO;
import com.arshiya.jobportal.dto.JobResponseDTO;
import com.arshiya.jobportal.entity.Job;
import com.arshiya.jobportal.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class HomeController {
    @Autowired
    private JobService jobService;     //Spring automatically gives the Controller a JobService object.
      //The Controller does not save the data itself.
                                          //It asks the Service:"Please save this job."
                                          //The Service then calls the Repository, and the Repository saves it in MySQL.

    @PostMapping("/jobs")
    public ResponseEntity<JobResponseDTO> addJob(@RequestBody JobDTO jobDTO) {

        Job job = new Job();

        job.setTitle(jobDTO.getTitle());
        job.setCompany(jobDTO.getCompany());
        job.setSalary(jobDTO.getSalary());
        job.setLocation(jobDTO.getLocation());

        Job savedJob = jobService.addJob(job);

        JobResponseDTO responseDTO = jobService.convertToDTO(savedJob);

        return ResponseEntity.status(201).body(responseDTO);
    }
    @GetMapping("/jobs")
    public List<JobResponseDTO> getAllJobs() {
        return jobService.getAllJobs();
    }
    @GetMapping("/jobs/{id}")
    public ResponseEntity<JobResponseDTO> getJobById(@PathVariable Integer id) {

        Optional<JobResponseDTO> job = jobService.getJobById(id);

        if (job.isPresent()) {
            return ResponseEntity.ok(job.get());
        }

        return ResponseEntity.notFound().build();
    }
    @DeleteMapping("/jobs/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable Integer id){
        jobService.deleteJob(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/jobs/{id}")
    public ResponseEntity<JobResponseDTO> updateJob(
            @PathVariable Integer id,
            @RequestBody JobDTO jobDTO) {

        Optional<JobResponseDTO> updatedJob =
                jobService.updateJob(id, jobDTO);

        if (updatedJob.isPresent()) {
            return ResponseEntity.ok(updatedJob.get());
        }

        return ResponseEntity.notFound().build();
    }







}
