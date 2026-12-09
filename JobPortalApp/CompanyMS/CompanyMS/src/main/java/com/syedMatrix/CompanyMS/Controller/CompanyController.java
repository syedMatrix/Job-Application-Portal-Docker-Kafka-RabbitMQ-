package com.syedMatrix.CompanyMS.Controller;


import com.syedMatrix.CompanyMS.Entity.Company;
import com.syedMatrix.CompanyMS.Service.CompanyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/company")
public class CompanyController {
    private CompanyService companyService;
    public CompanyController(CompanyService companyService){
        this.companyService=companyService;
    }
    @GetMapping
    public List<Company> getAllCompanies(){
        return companyService.getAllCompanies();
    }
    @PostMapping
    public ResponseEntity<String> createCompany(@RequestBody Company company){
        boolean isCreated=companyService.createCompany(company);
        if(isCreated)
            return new ResponseEntity<>("Created Company", HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    @PutMapping("/{id}")
    public ResponseEntity<String> updateCompany(@RequestBody Company company,@PathVariable Long id){
        boolean isUpdated= companyService.updateCompany(company,id);
        if(isUpdated)
            return new ResponseEntity<>("Updated ",HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCompany(@PathVariable Long id){
        boolean isDeleted=companyService.deleteCompany(id);
        if(isDeleted)
            return new ResponseEntity<>("Deleted Company",HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Company>> getCompanyById(@PathVariable Long id){
        return ResponseEntity.ok(companyService.getCompanyById(id));
    }

}
