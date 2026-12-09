package com.syedMatrix.JobMS.DTO;

import com.syedMatrix.JobMS.Entity.Job;
import com.syedMatrix.JobMS.Entity.external.Company;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class companyJobDTO {
    private Job job;
    private Company company;
}
