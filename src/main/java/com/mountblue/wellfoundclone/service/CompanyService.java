package com.mountblue.wellfoundclone.service;

import com.mountblue.wellfoundclone.dto.CreateCompanyRequestDto;
import com.mountblue.wellfoundclone.model.*;
import com.mountblue.wellfoundclone.repository.CompanyRepository;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CompanyService {
    private final CompanyRepository companyRepository;
    private final LocationService locationService;

    public CompanyService(CompanyRepository companies, LocationService locationService) {
        this.companyRepository = companies;
        this.locationService = locationService;
    }

    public Company createCompany(CreateCompanyRequestDto companyDto, String userEmail) {
        if (companyRepository.existsByCompanyNameIgnoreCase(companyDto.getCompanyName())) {
            return null;
        }

        Location location = locationService.saveLocation(companyDto.getCity(), companyDto.getState(), companyDto.getCountry());

        Company company = new Company();
        company.setCompanyName(companyDto.getCompanyName());
        company.setWorkEmail(companyDto.getWorkEmail());
        company.setUserName(companyDto.getUserName());
        company.setWebsite(companyDto.getWebsite());
        company.setRole(companyDto.getRole());
        company.setPitch(companyDto.getPitch());
        company.setPhone(companyDto.getPhone());
        company.setNumEmployees(companyDto.getNumEmployees());
        company.setTerms(companyDto.getTerms() != null && companyDto.getTerms().equals("on"));
        company.setLogoUrl(companyDto.getLogoUrl());
        company.setProfileUrl(companyDto.getProfileUrl());
//        company.setLogoPublicId(companyDto.getLogoPublicId());
//        company.setLogoPath(companyDto.getLogoPath());

        if(location.getCompanies()!= null)
            location.getCompanies().add(company);
        else {
            Set<Company> companies = new HashSet<>();
            companies.add(company);
            location.setCompanies(companies);
        }
        Set<Location> locations = new HashSet<>();
        locations.add(location);
        company.setLocations(locations);

        return companyRepository.save(company);
    }

    public List<Map<String, String>> searchCompaniesByName(String query) {
        List<Company> companies = companyRepository.findByCompanyNameContainingIgnoreCase(query);
        if(companies == null) return new ArrayList<>();
        List<Map<String, String>> result = new ArrayList<>(companies.size());
        for (Company company : companies) {
            Map<String, String> map = new HashMap<>();
            map.put("companyName", company.getCompanyName() == null ? "" : company.getCompanyName());
            map.put("userName",    company.getUserName()    == null ? "" : company.getUserName());
            if (company.getLogoUrl() != null) {
                map.put("logoUrl", company.getLogoUrl());
            }
            result.add(map); // <-- the missing line
        }
        return result;
    }

    public void updateCompany(Company company) {
        companyRepository.save(company);
    }

    public Company getCompanyById(Long companyId) {
        Optional<Company> optionalCompany = companyRepository.findById(companyId);
        return optionalCompany.orElse(null);
    }

    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }
}