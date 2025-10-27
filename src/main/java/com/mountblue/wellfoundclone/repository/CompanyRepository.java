package com.mountblue.wellfoundclone.repository;

import com.mountblue.wellfoundclone.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {
    boolean existsByCompanyNameIgnoreCase(String companyName);

    List<Company> findByCompanyNameContainingIgnoreCase(String query);
}
