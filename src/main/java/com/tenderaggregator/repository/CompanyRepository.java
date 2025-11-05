package com.tenderaggregator.repository;

import com.tenderaggregator.entity.Company;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class CompanyRepository {
    private final Map<Long, Company> companyMap = new HashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    public Company save(Company company) {
        if (company.getId() == null) {
            company.setId(counter.getAndIncrement());
        }
        companyMap.put(company.getId(), company);
        return company;
    }

    public Optional<Company> findById(Long id) {
        return Optional.ofNullable(companyMap.get(id));
    }

    public List<Company> findAll() {
        return new ArrayList<>(companyMap.values());
    }

    public List<Company> findByCategory(String category) {
        return companyMap.values().stream()
                .filter(company -> company.getCategories().contains(category))
                .collect(Collectors.toList());
    }

    public void deleteById(Long id) {
        companyMap.remove(id);
    }

    public void saveAll(List<Company> companies) {
        companies.forEach(this::save);
    }

    public long count() {
        return companyMap.size();
    }

    public void deleteAll() {
        companyMap.clear();
        counter.set(1);
    }
}
