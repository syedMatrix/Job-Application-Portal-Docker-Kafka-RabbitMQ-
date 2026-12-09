package com.syedMatrix.JobMS.serviceImpl;

import com.syedMatrix.JobMS.Client.CompanyClient;
import com.syedMatrix.JobMS.DTO.companyJobDTO;
import com.syedMatrix.JobMS.Entity.Job;
import com.syedMatrix.JobMS.Entity.external.Company;
import com.syedMatrix.JobMS.Repository.JobRepository;
import com.syedMatrix.JobMS.Service.JobService;
//import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JobServiceImpl implements JobService {
    private List<Job> jobs =new ArrayList<>();
    JobRepository jobRepository;
    public JobServiceImpl(JobRepository jobRepository){
        this.jobRepository=jobRepository;
    }
    @Autowired
    RestTemplate restTemplate;
    @Autowired
    CompanyClient companyClient;
    @Override
//    @CircuitBreaker(name = "jobBreaker",fallbackMethod = "jobBreakerFallBack")
    public List<companyJobDTO> getAll() {
        List<Job> jobs=jobRepository.findAll();
        return jobs.stream().map(this::convertToDTO).collect(Collectors.toList());
/*
        List<Company> companies = restTemplate.exchange(
                "http://localhost:8081/company",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Company>>() {}
        ).getBody();
*/
    }
    public List<String> jobBreakerFallBack(Exception exception){
        List<String> list=new ArrayList<>();
        list.add("Dummy");
        return list;
    }
    private companyJobDTO convertToDTO(Job job){
        companyJobDTO companyJobDTO=new companyJobDTO();
        companyJobDTO.setJob(job);
        Company company=companyClient.getCompany(job.getId());
//        Company company= restTemplate.getForObject("http://COMPANYMS:8081/company/"+job.getCompanyId(),Company.class);
        companyJobDTO.setCompany(company);
        return companyJobDTO;
    }
    @Override
    public boolean createJob(Job job) {
       Job savedJob=jobRepository.save(job);
       return savedJob.getId()!=0;
    }

    @Override
    public boolean deleteJob(Long id) {
        if(jobRepository.existsById(id)){
            jobRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public boolean updateJob(Job updateJob, Long id) {
        List<Job> jobs=jobRepository.findAll();
        Iterator<Job> jobIterator=jobs.iterator();
        while(jobIterator.hasNext()){
            Job job=jobIterator.next();
            if(job.getId()==id){
                job.setDescription(updateJob.getDescription());
                job.setLocation(updateJob.getLocation());
                job.setMinSalary(updateJob.getMinSalary());
                job.setMaxSalary(updateJob.getMaxSalary());
                job.setTitle(updateJob.getTitle());
                job.setCompanyId(updateJob.getCompanyId());
                jobRepository.save(job);
                return true;
            }
        }
        return false;
    }

    @Override
    public Optional<Job> getJob(Long id) {
        return jobRepository.findById(id);
    }
}
