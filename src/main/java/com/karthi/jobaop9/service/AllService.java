package com.karthi.jobaop9.service;



import com.karthi.jobaop9.model.JobModel;
import com.karthi.jobaop9.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class AllService {

    @Autowired
    JobRepo repository;

    public List<JobModel> getAllJobs(){
//        System.out.println(10/0);
        return repository.findAll();
    }

    public void addJob(JobModel jobModel){
        repository.save(jobModel);
    }

    public JobModel getJobById(Integer id) {
        return repository.findAllById(id);
    }

    public void updateJob(JobModel job) {
        repository.save(job);
    }

}
