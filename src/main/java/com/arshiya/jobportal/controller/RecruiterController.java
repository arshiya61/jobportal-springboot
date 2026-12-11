package com.arshiya.jobportal.controller;

import com.arshiya.jobportal.dto.RecruiterDTO;
import com.arshiya.jobportal.dto.RecruiterResponseDTO;
import com.arshiya.jobportal.service.RecruiterService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recruiters")
public class RecruiterController {

    @Autowired
    private RecruiterService recruiterService;

    @PostMapping
    public ResponseEntity<RecruiterResponseDTO> addRecruiter(
            @Valid @RequestBody RecruiterDTO recruiterDTO) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(recruiterService.addRecruiter(recruiterDTO));
    }

    @GetMapping
    public ResponseEntity<List<RecruiterResponseDTO>>
    getAllRecruiters() {

        return ResponseEntity.ok(
                recruiterService.getAllRecruiters());
    }
}