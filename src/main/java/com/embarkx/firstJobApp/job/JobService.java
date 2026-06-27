package com.embarkx.firstJobApp.job;

import org.springframework.http.ResponseEntity;

import java.util.List;

public interface JobService {

    List<Job> findAll();
    Job findJobById(Long id);
    ResponseEntity<String> createJob(Job job);
    Boolean deleteJobById(Long id);
    Boolean updateJob(Long id,Job job);
}
