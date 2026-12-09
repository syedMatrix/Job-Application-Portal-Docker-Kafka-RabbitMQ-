package com.syedMatrix.CompanyMS.Service;


import com.syedMatrix.CompanyMS.Entity.Company;

import java.util.List;
import java.util.Optional;

public interface CompanyService {
    public List<Company> getAllCompanies();
    public boolean createCompany(Company company);
    public boolean deleteCompany(Long id);
    public boolean updateCompany(Company company, Long id);
    public Optional<Company> getCompanyById(Long id);

}
