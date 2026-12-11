package com.arshiya.jobportal.dto;
import  java.util.List;
public class RecruiterResponseDTO {
    private Integer id;
    private String name;
    private String email;
    private String company;
    private List<JobResponseDTO> jobs;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public List<JobResponseDTO> getJobs() {
        return jobs;
    }

    public void setJobs(List<JobResponseDTO> jobs) {
        this.jobs = jobs;
    }
}
