package com.syedMatrix.CompanyMS.serviceImpl;


import com.syedMatrix.CompanyMS.Entity.Company;
import com.syedMatrix.CompanyMS.Repository.CompanyRepository;
import com.syedMatrix.CompanyMS.Service.CompanyService;
import org.springframework.stereotype.Service;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;

@Service
public class CompanyServiceImpl implements CompanyService {
    CompanyRepository companyRepository;
    private CompanyServiceImpl(CompanyRepository companyRepository){
        this.companyRepository=companyRepository;
    }
    @Override
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    @Override
    public boolean createCompany(Company company) {
       Company company1= companyRepository.save(company);

       return company1.getId()!=0;
    }

    @Override
    public boolean deleteCompany(Long id) {
        if(companyRepository.existsById(id)){
            companyRepository.deleteById(id);
            return true;
        }
        return false;

    }

    @Override
    public boolean updateCompany(Company updatedCompany, Long id) {
        List<Company> companies=companyRepository.findAll();
        Iterator<Company> companyIterator=companies.iterator();
        while(companyIterator.hasNext()){
            Company company=companyIterator.next();
            if(company.getId()==id){
                company.setDescription(updatedCompany.getDescription());
                company.setName(updatedCompany.getName());
                companyRepository.save(company);
                return true;
            }
        }
        return false;
    }

    @Override
    public Optional<Company> getCompanyById(Long id) {
        return companyRepository.findById(id);
    }
}
