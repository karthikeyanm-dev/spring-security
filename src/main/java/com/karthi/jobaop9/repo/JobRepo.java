package com.karthi.jobaop9.repo;

import com.karthi.jobaop9.model.JobModel;
import org.springframework.data.jpa.repository.JpaRepository;


public interface JobRepo extends JpaRepository<JobModel, Integer> {

    JobModel findAllById(int id);
}
