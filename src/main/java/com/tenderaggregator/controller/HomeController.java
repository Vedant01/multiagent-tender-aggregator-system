package com.tenderaggregator.controller;

import com.tenderaggregator.entity.Company;
import com.tenderaggregator.entity.Tender;
import com.tenderaggregator.service.CompanyService;
import com.tenderaggregator.service.TenderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Controller
public class HomeController {

    private final TenderService tenderService;
    private final CompanyService companyService;

    public HomeController(TenderService tenderService, CompanyService companyService) {
        this.tenderService = tenderService;
        this.companyService = companyService;
        initializeSampleData();
    }

    @GetMapping("/")
    public String home(Model model) {
        List<Tender> tenders = tenderService.getAllTenders();
        List<Company> companies = companyService.getAllCompanies();
        
        model.addAttribute("tenders", tenders);
        model.addAttribute("companies", companies);
        model.addAttribute("categories", Arrays.asList("Construction", "IT Services", "Healthcare", "Education", "Transportation"));
        
        return "index";
    }

    @GetMapping("/tenders")
    public String viewTenders(@RequestParam(required = false) String category, Model model) {
        List<Tender> tenders = category == null || category.isEmpty() 
                ? tenderService.getAllTenders() 
                : tenderService.getTendersByCategory(category);
        
        model.addAttribute("tenders", tenders);
        model.addAttribute("categories", Arrays.asList("Construction", "IT Services", "Healthcare", "Education", "Transportation"));
        model.addAttribute("selectedCategory", category);
        
        return "tenders";
    }

    @GetMapping("/companies")
    public String viewCompanies(@RequestParam(required = false) String category, Model model) {
        List<Company> companies = category == null || category.isEmpty() 
                ? companyService.getAllCompanies() 
                : companyService.getCompaniesByCategory(category);
        
        model.addAttribute("companies", companies);
        model.addAttribute("categories", Arrays.asList("Construction", "IT Services", "Healthcare", "Education", "Transportation"));
        model.addAttribute("selectedCategory", category);
        
        return "companies";
    }

    @GetMapping("/tender-details")
    public String viewTenderDetails(@RequestParam Long id, Model model) {
        Tender tender = tenderService.getTenderById(id)
                .orElseThrow(() -> new RuntimeException("Tender not found with id " + id));
        
        // Find matching companies based on tender category
        List<Company> matchingCompanies = companyService.getCompaniesByCategory(tender.getCategory());
        
        model.addAttribute("tender", tender);
        model.addAttribute("matchingCompanies", matchingCompanies);
        
        return "tender-details";
    }

    @GetMapping("/company-details")
    public String viewCompanyDetails(@RequestParam Long id, Model model) {
        Company company = companyService.getCompanyById(id)
                .orElseThrow(() -> new RuntimeException("Company not found with id " + id));
        
        // Find relevant tenders for the company
        List<Tender> relevantTenders = tenderService.getTendersByCategory(
                company.getCategories().get(0)); // Simplified: using first category
        
        model.addAttribute("company", company);
        model.addAttribute("relevantTenders", relevantTenders);
        
        return "company-details";
    }

    private void initializeSampleData() {
        // Only add sample data if the database is empty
        if (tenderService.getAllTenders().isEmpty()) {
            // Sample Tenders
            Tender tender1 = new Tender();
            tender1.setTitle("Construction of New Government Hospital");
            tender1.setDescription("Construction of a 200-bed multi-specialty hospital in the city center.");
            tender1.setGovernmentDepartment("Ministry of Health");
            tender1.setCategory("Healthcare");
            tender1.setEstimatedValue(5000000.00);
            tender1.setPublishDate(LocalDate.now().minusDays(10));
            tender1.setDeadline(LocalDate.now().plusDays(30));
            tender1.setStatus("Open");
            tender1.setRequirements("ISO 9001 certification, Minimum 5 years of experience in hospital construction");
            tender1.setLocation("New Delhi");
            tenderService.createTender(tender1);

            Tender tender2 = new Tender();
            tender2.setTitle("E-Governance Portal Development");
            tender2.setDescription("Development of a comprehensive e-governance portal for citizen services.");
            tender2.setGovernmentDepartment("Ministry of Electronics and IT");
            tender2.setCategory("IT Services");
            tender2.setEstimatedValue(1200000.00);
            tender2.setPublishDate(LocalDate.now().minusDays(5));
            tender2.setDeadline(LocalDate.now().plusDays(20));
            tender2.setStatus("Open");
            tender2.setRequirements("CMMI Level 3, Experience in developing government portals");
            tender2.setLocation("Bangalore");
            tenderService.createTender(tender2);

            Tender tender3 = new Tender();
            tender3.setTitle("Smart City Infrastructure Project");
            tender3.setDescription("Implementation of smart city solutions including IoT sensors, traffic management systems, and public Wi-Fi infrastructure.");
            tender3.setGovernmentDepartment("Ministry of Urban Development");
            tender3.setCategory("IT Services");
            tender3.setEstimatedValue(8500000.00);
            tender3.setPublishDate(LocalDate.now().minusDays(15));
            tender3.setDeadline(LocalDate.now().plusDays(45));
            tender3.setStatus("Open");
            tender3.setRequirements("Experience in IoT implementations, Smart city projects, ISO 27001 certification");
            tender3.setLocation("Pune");
            tenderService.createTender(tender3);

            Tender tender4 = new Tender();
            tender4.setTitle("Highway Construction and Maintenance");
            tender4.setDescription("Construction of 50km highway with toll plaza and maintenance for 5 years.");
            tender4.setGovernmentDepartment("Ministry of Road Transport and Highways");
            tender4.setCategory("Construction");
            tender4.setEstimatedValue(25000000.00);
            tender4.setPublishDate(LocalDate.now().minusDays(20));
            tender4.setDeadline(LocalDate.now().plusDays(60));
            tender4.setStatus("Open");
            tender4.setRequirements("Previous highway construction experience, ISO 9001, Minimum 10 years in business");
            tender4.setLocation("Jaipur");
            tenderService.createTender(tender4);

            Tender tender5 = new Tender();
            tender5.setTitle("School Building Renovation");
            tender5.setDescription("Renovation and modernization of 20 government schools including classrooms, laboratories, and sports facilities.");
            tender5.setGovernmentDepartment("Ministry of Education");
            tender5.setCategory("Education");
            tender5.setEstimatedValue(3500000.00);
            tender5.setPublishDate(LocalDate.now().minusDays(8));
            tender5.setDeadline(LocalDate.now().plusDays(25));
            tender5.setStatus("Open");
            tender5.setRequirements("Experience in educational infrastructure, Safety certifications");
            tender5.setLocation("Chennai");
            tenderService.createTender(tender5);

            Tender tender6 = new Tender();
            tender6.setTitle("Public Transportation Fleet Modernization");
            tender6.setDescription("Supply and maintenance of 100 electric buses for city public transport.");
            tender6.setGovernmentDepartment("Ministry of Transport");
            tender6.setCategory("Transportation");
            tender6.setEstimatedValue(15000000.00);
            tender6.setPublishDate(LocalDate.now().minusDays(12));
            tender6.setDeadline(LocalDate.now().plusDays(40));
            tender6.setStatus("Open");
            tender6.setRequirements("Electric vehicle manufacturing experience, After-sales service network");
            tender6.setLocation("Hyderabad");
            tenderService.createTender(tender6);

            // Sample Companies
            Company company1 = new Company();
            company1.setName("InfraBuild Solutions");
            company1.setDescription("Leading construction company specializing in healthcare infrastructure with over 15 years of experience.");
            company1.setIndustry("Construction");
            company1.setLocation("Mumbai");
            company1.setYearEstablished(2005);
            company1.setContactEmail("contact@infrabuild.com");
            company1.setWebsite("www.infrabuild.com");
            company1.setCategories(List.of("Healthcare", "Construction"));
            company1.setAnnualRevenue(150000000.00);
            company1.setEmployeeCount(1200);
            company1.setCertifications(List.of("ISO 9001", "ISO 45001"));
            companyService.createCompany(company1);

            Company company2 = new Company();
            company2.setName("TechNova Systems");
            company2.setDescription("Award-winning IT solutions provider specializing in e-governance and enterprise applications.");
            company2.setIndustry("Information Technology");
            company2.setLocation("Bangalore");
            company2.setYearEstablished(2010);
            company2.setContactEmail("info@technova.com");
            company2.setWebsite("www.technova.com");
            company2.setCategories(List.of("IT Services"));
            company2.setAnnualRevenue(75000000.00);
            company2.setEmployeeCount(450);
            company2.setCertifications(List.of("CMMI Level 3", "ISO 27001"));
            companyService.createCompany(company2);

            Company company3 = new Company();
            company3.setName("EduTech Builders");
            company3.setDescription("Specialized in educational infrastructure development with focus on modern learning environments and sustainable construction.");
            company3.setIndustry("Construction & Education");
            company3.setLocation("Chennai");
            company3.setYearEstablished(2008);
            company3.setContactEmail("contact@edutechbuilders.com");
            company3.setWebsite("www.edutechbuilders.com");
            company3.setCategories(List.of("Education", "Construction"));
            company3.setAnnualRevenue(45000000.00);
            company3.setEmployeeCount(320);
            company3.setCertifications(List.of("ISO 9001", "Green Building Certification"));
            companyService.createCompany(company3);

            Company company4 = new Company();
            company4.setName("SmartTransit Solutions");
            company4.setDescription("Leading provider of electric vehicles and smart transportation solutions for public and private sectors.");
            company4.setIndustry("Transportation & Automotive");
            company4.setLocation("Hyderabad");
            company4.setYearEstablished(2012);
            company4.setContactEmail("info@smarttransit.com");
            company4.setWebsite("www.smarttransit.com");
            company4.setCategories(List.of("Transportation"));
            company4.setAnnualRevenue(120000000.00);
            company4.setEmployeeCount(850);
            company4.setCertifications(List.of("ISO 9001", "ISO 14001", "Electric Vehicle Certification"));
            companyService.createCompany(company4);

            Company company5 = new Company();
            company5.setName("MegaInfra Corp");
            company5.setDescription("Large-scale infrastructure development company with expertise in highways, bridges, and urban development projects.");
            company5.setIndustry("Construction & Infrastructure");
            company5.setLocation("Jaipur");
            company5.setYearEstablished(2003);
            company5.setContactEmail("contact@megainfra.com");
            company5.setWebsite("www.megainfra.com");
            company5.setCategories(List.of("Construction", "Transportation"));
            company5.setAnnualRevenue(280000000.00);
            company5.setEmployeeCount(2500);
            company5.setCertifications(List.of("ISO 9001", "ISO 45001", "ISO 14001"));
            companyService.createCompany(company5);

            Company company6 = new Company();
            company6.setName("HealthCare Infra Ltd");
            company6.setDescription("Specialized healthcare infrastructure company with experience in building hospitals, clinics, and medical research facilities.");
            company6.setIndustry("Healthcare Construction");
            company6.setLocation("New Delhi");
            company6.setYearEstablished(2006);
            company6.setContactEmail("info@healthcareinfra.com");
            company6.setWebsite("www.healthcareinfra.com");
            company6.setCategories(List.of("Healthcare", "Construction"));
            company6.setAnnualRevenue(95000000.00);
            company6.setEmployeeCount(680);
            company6.setCertifications(List.of("ISO 9001", "Healthcare Facility Certification"));
            companyService.createCompany(company6);
        }
    }
}
