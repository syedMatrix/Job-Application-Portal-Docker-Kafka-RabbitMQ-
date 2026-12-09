package com.syedMatrix.JobMS.Client;

import com.syedMatrix.JobMS.Entity.external.Company;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
@FeignClient(name = "CompanyMS")
public interface CompanyClient {
    @GetMapping("/company/{id}")
    public Company getCompany(@PathVariable long id);
}
