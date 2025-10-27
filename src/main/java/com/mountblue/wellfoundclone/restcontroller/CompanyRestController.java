package com.mountblue.wellfoundclone.restcontroller;

import com.mountblue.wellfoundclone.service.CompanyService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/companies")
public class CompanyRestController {
    private final CompanyService companyService;

    public CompanyRestController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @GetMapping("/search")
    public List<Map<String, String>> searchCompanies(@RequestParam String query) {
        List<Map<String, String>> companies = companyService.searchCompaniesByName(query);
        if (companies == null) companies = new ArrayList<>();

        companies.add(Map.of(
                "key", "openai",
                "companyName", "OpenAI",
                "logoUrl", "https://logo.clearbit.com/openai.com",
                "url", "https://openai.com"
        ));
        companies.add(Map.of(
                "key", "microsoft",
                "companyName", "Microsoft",
                "logoUrl", "https://logo.clearbit.com/microsoft.com",
                "url", "https://microsoft.com"
        ));
        companies.add(Map.of(
                "key", "google",
                "companyName", "Google",
                "logoUrl", "https://logo.clearbit.com/google.com",
                "url", "https://google.com"
        ));

        return companies.stream()
                .filter(c -> {
                    String name = c.get("companyName");
                    return name != null && name.toLowerCase().contains(query.toLowerCase());
                })
                .toList();
    }

}
