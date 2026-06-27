package com.embarkx.firstJobApp.job;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class JobController {

    private JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping("/jobs")
    public ResponseEntity<List<Job>> findAll(){
        return ResponseEntity.ok(jobService.findAll());
    }

    @PostMapping("/jobs")
    public ResponseEntity<String> createJob(@RequestBody Job job) {
        return jobService.createJob(job);
    }

    @GetMapping("/jobs/{id}")
    public ResponseEntity<Job> findJobById(@PathVariable Long id){
        Job job = jobService.findJobById(id);
        if (null != job) {
            return new ResponseEntity<>(job, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/jobs/{id}")
    public ResponseEntity<String> deleteJobById(@PathVariable Long id) {
        Boolean delete = jobService.deleteJobById(id);
        if (delete) {
            return ResponseEntity.ok("Job Deleted !");
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/jobs/{id}")
    public ResponseEntity<String> updateJob(@PathVariable Long id, @RequestBody Job updateJob) {
        Boolean update = jobService.updateJob(id,updateJob);
        if (update) {
            return ResponseEntity.ok("Job Updated !");
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}

/*
GET /jobs - get all jobs
GET /jobs/{id} - get a specific job
POST /jobs - create a job
DELETE /jobs/{id} - delete a job by id
PUT /jobs/{id} - update a specific job by job id
 */
