package com.syedMatrix.JobMS.Repository;


import com.syedMatrix.JobMS.Entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job,Long> {
}
