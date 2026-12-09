package com.syedMatrix.JobMS.Service;


import com.syedMatrix.JobMS.DTO.companyJobDTO;
import com.syedMatrix.JobMS.Entity.Job;

import java.util.List;
import java.util.Optional;

public interface JobService {
    public List<companyJobDTO> getAll();
    public boolean createJob(Job job);
    public boolean deleteJob(Long id);
    public boolean updateJob(Job updateJob, Long id);
    public Optional<Job> getJob(Long id);

}
