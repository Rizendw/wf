package com.mountblue.wellfoundclone.controller;

import com.mountblue.wellfoundclone.dto.ShowCompanyWithJobResponseDto;
import com.mountblue.wellfoundclone.model.Company;
import com.mountblue.wellfoundclone.service.CompanyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/")
public class HomeController {
    private final CompanyService companyService;

    public HomeController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @GetMapping
    public String index() {
        return "index";
    }

    @GetMapping("/overview")
    public String overview() {
        return "overview";
    }

    @GetMapping("/discover")
    public String discover() {
        return "discover";
    }

    @GetMapping("/show-jobs")
    public String showJobsByCompany(Model model) {
        List<Company> companyList = companyService.getAllCompanies();
        List<ShowCompanyWithJobResponseDto> companies = companyList.stream()
                .map(ShowCompanyWithJobResponseDto::from)
                .toList();
        model.addAttribute("companies", companies);
        return "company-jobs";
    }
}
