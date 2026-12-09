package com.syedMatrix.CompanyMS.Repository;

import com.syedMatrix.CompanyMS.Entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyRepository extends JpaRepository<Company,Long> {
}
