package com.arshiya.jobportal.repository;

import com.arshiya.jobportal.entity.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;





public interface RecruiterRepository extends JpaRepository<Recruiter,Integer> {
    boolean existsByEmail(String email);
}
