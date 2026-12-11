package com.arshiya.jobportal.service;

import com.arshiya.jobportal.dto.RecruiterDTO;
import com.arshiya.jobportal.dto.RecruiterResponseDTO;
import com.arshiya.jobportal.dto.JobResponseDTO;
import com.arshiya.jobportal.entity.Recruiter;
import com.arshiya.jobportal.entity.Job;
import com.arshiya.jobportal.repository.RecruiterRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.arshiya.jobportal.exception.DuplicateEmailException;
import java.util.List;
import java.util.ArrayList;

@Service
public class RecruiterService {

    @Autowired
    private RecruiterRepository recruiterRepository;

    public RecruiterResponseDTO addRecruiter(
            RecruiterDTO recruiterDTO) {

        if (recruiterRepository.existsByEmail(
                recruiterDTO.getEmail())) {

            throw new DuplicateEmailException(
                    "Email already exists: "
                            + recruiterDTO.getEmail());
        }

        Recruiter recruiter = new Recruiter();

        recruiter.setName(recruiterDTO.getName());
        recruiter.setEmail(recruiterDTO.getEmail());
        recruiter.setCompany(recruiterDTO.getCompany());

        Recruiter savedRecruiter =
                recruiterRepository.save(recruiter);

        return convertToDTO(savedRecruiter);
    }

    @Transactional(readOnly = true)
    public List<RecruiterResponseDTO> getAllRecruiters() {

        List<Recruiter> recruiters =
                recruiterRepository.findAll();

        List<RecruiterResponseDTO> response =
                new ArrayList<>();

        for (Recruiter recruiter : recruiters) {
            response.add(convertToDTO(recruiter));
        }

        return response;
    }

    private RecruiterResponseDTO convertToDTO(
            Recruiter recruiter) {

        RecruiterResponseDTO dto =
                new RecruiterResponseDTO();

        dto.setId(recruiter.getId());
        dto.setName(recruiter.getName());
        dto.setEmail(recruiter.getEmail());
        dto.setCompany(recruiter.getCompany());

        List<JobResponseDTO> jobDTOs = new ArrayList<>();

        for (Job job : recruiter.getJobs()) {

            JobResponseDTO jobDTO = new JobResponseDTO();

            jobDTO.setId(job.getId());
            jobDTO.setTitle(job.getTitle());
            jobDTO.setCompany(job.getCompany());
            jobDTO.setSalary(job.getSalary());
            jobDTO.setLocation(job.getLocation());
            jobDTO.setRecruiterId(recruiter.getId());

            jobDTOs.add(jobDTO);
        }

        dto.setJobs(jobDTOs);

        return dto;
    }
}