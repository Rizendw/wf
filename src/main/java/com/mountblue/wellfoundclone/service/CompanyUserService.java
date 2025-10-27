package com.mountblue.wellfoundclone.service;

import com.mountblue.wellfoundclone.model.Company;
import com.mountblue.wellfoundclone.model.CompanyUser;
import com.mountblue.wellfoundclone.repository.CompanyUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class CompanyUserService {
    private final CompanyUserRepository companyUserRepository;
    private final CompanyService companyService;

    @Autowired
    public CompanyUserService(CompanyUserRepository companyUserRepository, CompanyService companyService) {
        this.companyUserRepository = companyUserRepository;
        this.companyService = companyService;
    }

    public boolean addUserToCompany(Long companyId, Set<String> emails) {
        Company company = companyService.getCompanyById(companyId);
        if (company != null && emails != null) {
            if(company.getCompanyUsers() == null){
                company.setCompanyUsers(new HashSet<CompanyUser>());
            }
            Set<CompanyUser> companyUsers = company.getCompanyUsers();
            for (String email : emails) {
                if(email==null || email.trim().isEmpty()){
                    continue;
                }
                CompanyUser companyUser = new CompanyUser();
                companyUser.setEmail(email.trim());
                companyUser.setCompany(company);
                companyUsers.add(companyUser);
            }
            company.setCompanyUsers(companyUsers);
            companyService.updateCompany(company);
            return true;
        }
        return false;
    }
}
