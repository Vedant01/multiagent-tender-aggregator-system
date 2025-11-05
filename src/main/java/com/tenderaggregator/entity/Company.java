package com.tenderaggregator.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "companies")
@Data
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    
    @Column(length = 1000)
    private String description;
    
    private String industry;
    private String location;
    private int yearEstablished;
    private String contactEmail;
    private String website;
    
    @ElementCollection
    @CollectionTable(name = "company_categories", joinColumns = @JoinColumn(name = "company_id"))
    @Column(name = "category")
    private List<String> categories;
    
    private double annualRevenue;
    private int employeeCount;
    
    @ElementCollection
    @CollectionTable(name = "company_certifications", joinColumns = @JoinColumn(name = "company_id"))
    @Column(name = "certification")
    private List<String> certifications;
}
