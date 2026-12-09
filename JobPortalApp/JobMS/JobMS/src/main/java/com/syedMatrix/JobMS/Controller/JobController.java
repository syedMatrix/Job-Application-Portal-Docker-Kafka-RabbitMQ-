package com.syedMatrix.JobMS.Controller;

import com.syedMatrix.JobMS.Client.Producer.JobCompanyProducer;
import com.syedMatrix.JobMS.DTO.companyJobDTO;
import com.syedMatrix.JobMS.Entity.Job;
import com.syedMatrix.JobMS.Service.JobService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/jobs")
public class JobController {
    private List<Job> jobs =new ArrayList<>();
    JobService jobService;
    private JobCompanyProducer jobCompanyProducer;
    public JobController(JobService jobService,JobCompanyProducer jobCompanyProducer){
        this.jobService=jobService;
        this.jobCompanyProducer=jobCompanyProducer;
    }
    @GetMapping
    public ResponseEntity<List<companyJobDTO>> getAll(){
        return ResponseEntity.ok(jobService.getAll());
    }

    @PostMapping
    public ResponseEntity<String> createJob(@RequestBody Job job){
         boolean isCreated=jobService.createJob(job);
         if(isCreated){
             jobCompanyProducer.sendMessage("Doneee RabbitMQ ");
             return new ResponseEntity<>("Job Created Successfully",HttpStatus.OK);
         }
         return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @DeleteMapping(params = "id")
    public ResponseEntity<String> deleteJob(@RequestParam Long id){
        boolean isDeleted=jobService.deleteJob(id);
        if(isDeleted)
            return new ResponseEntity<>("Deleted Job",HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping(params = "id")
    public ResponseEntity<String> updateJob(@RequestBody Job updateJob,@RequestParam Long id){
        boolean isUpdated= jobService.updateJob(updateJob,id);
        if(isUpdated)
            return new ResponseEntity<>("Updated ",HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @GetMapping(params = "id")
    public ResponseEntity<Optional<Job>> getJob(@RequestParam Long id){
        Optional<Job> job=jobService.getJob(id);
        if(!job.isEmpty())
            return new ResponseEntity<>(job, HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
