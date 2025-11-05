package com.tenderaggregator.service;

import com.tenderaggregator.entity.Company;
import com.tenderaggregator.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;

    @Autowired
    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    public Optional<Company> getCompanyById(Long id) {
        return companyRepository.findById(id);
    }

    public Company createCompany(Company company) {
        return companyRepository.save(company);
    }

    public Company updateCompany(Long id, Company companyDetails) {
        return companyRepository.findById(id).map(company -> {
            company.setName(companyDetails.getName());
            company.setDescription(companyDetails.getDescription());
            company.setIndustry(companyDetails.getIndustry());
            company.setLocation(companyDetails.getLocation());
            company.setContactEmail(companyDetails.getContactEmail());
            company.setWebsite(companyDetails.getWebsite());
            company.setCategories(companyDetails.getCategories());
            company.setAnnualRevenue(companyDetails.getAnnualRevenue());
            company.setEmployeeCount(companyDetails.getEmployeeCount());
            company.setCertifications(companyDetails.getCertifications());
            return companyRepository.save(company);
        }).orElseThrow(() -> new RuntimeException("Company not found with id " + id));
    }

    public void deleteCompany(Long id) {
        companyRepository.deleteById(id);
    }

    public List<Company> getCompaniesByCategory(String category) {
        return companyRepository.findByCategory(category);
    }
}
