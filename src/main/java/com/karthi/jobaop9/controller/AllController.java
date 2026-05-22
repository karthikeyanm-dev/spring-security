package com.karthi.jobaop9.controller;

import com.karthi.jobaop9.model.JobModel;
import com.karthi.jobaop9.service.AllService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class AllController {

    @Autowired
    AllService service;
    @GetMapping("/jobs")
    public List<JobModel> getAllJob(){
        return service.getAllJobs();
    };


    @GetMapping("/jobs/{id}")
    public JobModel getJobById(@PathVariable Integer id){
        return service.getJobById(id);
    }

    @PostMapping("/jobs")
    public ResponseEntity<String> success(@RequestBody JobModel jobModel) {
        service.addJob(jobModel);
        return ResponseEntity.ok("Sucess");
    }


    @PutMapping("/jobs/{id}")
    public ResponseEntity<String> updateJob(@PathVariable long id, @RequestBody JobModel jobModel) {
        jobModel.setId((int) id);
        service.updateJob(jobModel);
        return ResponseEntity.ok("Done");
    }

}
