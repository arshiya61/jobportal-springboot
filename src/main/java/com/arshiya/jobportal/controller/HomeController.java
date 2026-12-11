package com.arshiya.jobportal.controller;

import com.arshiya.jobportal.dto.JobDTO;
import com.arshiya.jobportal.dto.JobResponseDTO;
import com.arshiya.jobportal.entity.Job;
import com.arshiya.jobportal.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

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
    public ResponseEntity<JobResponseDTO> addJob(
            @Valid @RequestBody JobDTO jobDTO) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(jobService.addJob(jobDTO));
    }
    @GetMapping("/jobs")
    public List<JobResponseDTO> getAllJobs() {
        return jobService.getAllJobs();
    }
    @GetMapping("/jobs/{id}")
    public ResponseEntity<JobResponseDTO> getJobById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(jobService.getJobById(id));
    }
    @DeleteMapping("/jobs/{id}")
    public ResponseEntity<Void> deleteJob(
            @PathVariable Integer id) {

        jobService.deleteJob(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/jobs/{id}")
    public ResponseEntity<JobResponseDTO> updateJob(
            @PathVariable Integer id,
            @Valid @RequestBody JobDTO jobDTO) {

        return ResponseEntity.ok(
                jobService.updateJob(id, jobDTO));
    }







}
