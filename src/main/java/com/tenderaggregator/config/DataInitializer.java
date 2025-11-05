package com.tenderaggregator.config;

import com.tenderaggregator.entity.Company;
import com.tenderaggregator.entity.Tender;
import com.tenderaggregator.repository.CompanyRepository;
import com.tenderaggregator.repository.TenderRepository;
import com.tenderaggregator.service.CsvLoaderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final TenderRepository tenderRepository;
    private final CompanyRepository companyRepository;
    private final CsvLoaderService csvLoaderService;

    public DataInitializer(TenderRepository tenderRepository, CompanyRepository companyRepository, 
                          CsvLoaderService csvLoaderService) {
        this.tenderRepository = tenderRepository;
        this.companyRepository = companyRepository;
        this.csvLoaderService = csvLoaderService;
    }

    @Override
    public void run(String... args) {
        // Load tenders from CSV
        System.out.println("Loading tenders from CSV...");
        List<Tender> tendersFromCsv = csvLoaderService.loadTendersFromCsv("tenders_dataset.csv");
        tenderRepository.saveAll(tendersFromCsv);
        System.out.println("Loaded " + tendersFromCsv.size() + " tenders from CSV");
        
        // Initialize sample companies
        initializeCompanies();
    }
    
    private void initializeCompanies() {
        // Clear existing companies to ensure fresh data on each restart
        long existingCount = companyRepository.count();
        if (existingCount > 0) {
            System.out.println("Clearing " + existingCount + " existing companies...");
            companyRepository.deleteAll();
        }
        
        System.out.println("Initializing 18 companies...");

        // Sample Companies
        Company company1 = new Company();
        company1.setName("InfraBuild Solutions");
        company1.setDescription("Leading construction company specializing in healthcare infrastructure with over 15 years of experience in building hospitals, clinics, and medical research facilities across India.");
        company1.setIndustry("Construction");
        company1.setLocation("Mumbai");
        company1.setYearEstablished(2005);
        company1.setContactEmail("contact@infrabuild.com");
        company1.setWebsite("www.infrabuild.com");
        company1.setCategories(List.of("Healthcare", "Construction"));
        company1.setAnnualRevenue(150000000.00);
        company1.setEmployeeCount(1200);
        company1.setCertifications(List.of("ISO 9001", "ISO 45001"));
        companyRepository.save(company1);

        Company company2 = new Company();
        company2.setName("TechNova Systems");
        company2.setDescription("Award-winning IT solutions provider specializing in e-governance and enterprise applications with expertise in cloud computing, AI, and blockchain technologies.");
        company2.setIndustry("Information Technology");
        company2.setLocation("Bangalore");
        company2.setYearEstablished(2010);
        company2.setContactEmail("info@technova.com");
        company2.setWebsite("www.technova.com");
        company2.setCategories(List.of("IT Services"));
        company2.setAnnualRevenue(75000000.00);
        company2.setEmployeeCount(450);
        company2.setCertifications(List.of("CMMI Level 3", "ISO 27001"));
        companyRepository.save(company2);

        Company company3 = new Company();
        company3.setName("EduTech Builders");
        company3.setDescription("Specialized in educational infrastructure development with focus on modern learning environments, sustainable construction, and smart classroom integration.");
        company3.setIndustry("Construction & Education");
        company3.setLocation("Chennai");
        company3.setYearEstablished(2008);
        company3.setContactEmail("contact@edutechbuilders.com");
        company3.setWebsite("www.edutechbuilders.com");
        company3.setCategories(List.of("Education", "Construction"));
        company3.setAnnualRevenue(45000000.00);
        company3.setEmployeeCount(320);
        company3.setCertifications(List.of("ISO 9001", "Green Building Certification"));
        companyRepository.save(company3);

        Company company4 = new Company();
        company4.setName("SmartTransit Solutions");
        company4.setDescription("Leading provider of electric vehicles and smart transportation solutions for public and private sectors with focus on sustainability and innovation.");
        company4.setIndustry("Transportation & Automotive");
        company4.setLocation("Hyderabad");
        company4.setYearEstablished(2012);
        company4.setContactEmail("info@smarttransit.com");
        company4.setWebsite("www.smarttransit.com");
        company4.setCategories(List.of("Transportation"));
        company4.setAnnualRevenue(120000000.00);
        company4.setEmployeeCount(850);
        company4.setCertifications(List.of("ISO 9001", "ISO 14001", "Electric Vehicle Certification"));
        companyRepository.save(company4);

        Company company5 = new Company();
        company5.setName("MegaInfra Corp");
        company5.setDescription("Large-scale infrastructure development company with expertise in highways, bridges, and urban development projects. Known for timely delivery and quality execution.");
        company5.setIndustry("Construction & Infrastructure");
        company5.setLocation("Jaipur");
        company5.setYearEstablished(2003);
        company5.setContactEmail("contact@megainfra.com");
        company5.setWebsite("www.megainfra.com");
        company5.setCategories(List.of("Construction", "Transportation"));
        company5.setAnnualRevenue(280000000.00);
        company5.setEmployeeCount(2500);
        company5.setCertifications(List.of("ISO 9001", "ISO 45001", "ISO 14001"));
        companyRepository.save(company5);

        Company company6 = new Company();
        company6.setName("HealthCare Infra Ltd");
        company6.setDescription("Specialized healthcare infrastructure company with experience in building hospitals, clinics, and medical research facilities with cutting-edge technology integration.");
        company6.setIndustry("Healthcare Construction");
        company6.setLocation("New Delhi");
        company6.setYearEstablished(2006);
        company6.setContactEmail("info@healthcareinfra.com");
        company6.setWebsite("www.healthcareinfra.com");
        company6.setCategories(List.of("Healthcare", "Construction"));
        company6.setAnnualRevenue(95000000.00);
        company6.setEmployeeCount(680);
        company6.setCertifications(List.of("ISO 9001", "Healthcare Facility Certification"));
        companyRepository.save(company6);

        // Energy Sector Companies
        Company company7 = new Company();
        company7.setName("GreenPower Energy Solutions");
        company7.setDescription("Leading renewable energy company specializing in solar, wind, and hydroelectric power projects. Expertise in grid integration, energy storage systems, and sustainable power generation across India.");
        company7.setIndustry("Renewable Energy");
        company7.setLocation("Pune");
        company7.setYearEstablished(2009);
        company7.setContactEmail("contact@greenpower.com");
        company7.setWebsite("www.greenpower.com");
        company7.setCategories(List.of("Energy", "Technology"));
        company7.setAnnualRevenue(185000000.00);
        company7.setEmployeeCount(950);
        company7.setCertifications(List.of("ISO 9001", "ISO 14001", "ISO 50001"));
        companyRepository.save(company7);

        Company company8 = new Company();
        company8.setName("PowerGrid Innovations");
        company8.setDescription("Smart grid technology and power distribution company with focus on transmission infrastructure, energy management systems, and grid modernization projects.");
        company8.setIndustry("Power & Energy");
        company8.setLocation("Bangalore");
        company8.setYearEstablished(2007);
        company8.setContactEmail("info@powergrid-innovations.com");
        company8.setWebsite("www.powergrid-innovations.com");
        company8.setCategories(List.of("Energy", "Infrastructure", "Technology"));
        company8.setAnnualRevenue(220000000.00);
        company8.setEmployeeCount(1400);
        company8.setCertifications(List.of("ISO 9001", "ISO 27001", "ISO 50001"));
        companyRepository.save(company8);

        // Agriculture Sector Companies
        Company company9 = new Company();
        company9.setName("AgriTech Innovations");
        company9.setDescription("Modern agricultural technology company providing smart farming solutions, IoT-based irrigation systems, crop monitoring, and agritech platforms for sustainable farming.");
        company9.setIndustry("Agriculture Technology");
        company9.setLocation("Ahmedabad");
        company9.setYearEstablished(2013);
        company9.setContactEmail("contact@agritech-innovations.com");
        company9.setWebsite("www.agritech-innovations.com");
        company9.setCategories(List.of("Agriculture", "Technology"));
        company9.setAnnualRevenue(65000000.00);
        company9.setEmployeeCount(420);
        company9.setCertifications(List.of("ISO 9001", "Organic Certification", "CMMI Level 3"));
        companyRepository.save(company9);

        Company company10 = new Company();
        company10.setName("FarmInfra Solutions");
        company10.setDescription("Agricultural infrastructure development company specializing in cold storage facilities, processing plants, irrigation systems, and rural development projects.");
        company10.setIndustry("Agriculture & Infrastructure");
        company10.setLocation("Lucknow");
        company10.setYearEstablished(2010);
        company10.setContactEmail("info@farminfra.com");
        company10.setWebsite("www.farminfra.com");
        company10.setCategories(List.of("Agriculture", "Infrastructure", "Construction"));
        company10.setAnnualRevenue(78000000.00);
        company10.setEmployeeCount(550);
        company10.setCertifications(List.of("ISO 9001", "ISO 14001", "Food Safety Certification"));
        companyRepository.save(company10);

        // Technology Sector Companies
        Company company11 = new Company();
        company11.setName("AI Dynamics Labs");
        company11.setDescription("Cutting-edge AI and machine learning company providing solutions in computer vision, natural language processing, robotics, and automation for government and enterprise sectors.");
        company11.setIndustry("Artificial Intelligence");
        company11.setLocation("Bangalore");
        company11.setYearEstablished(2015);
        company11.setContactEmail("contact@aidynamics.com");
        company11.setWebsite("www.aidynamics.com");
        company11.setCategories(List.of("Technology", "IT Services"));
        company11.setAnnualRevenue(92000000.00);
        company11.setEmployeeCount(380);
        company11.setCertifications(List.of("ISO 27001", "CMMI Level 5", "AI Ethics Certification"));
        companyRepository.save(company11);

        Company company12 = new Company();
        company12.setName("Quantum Computing Systems");
        company12.setDescription("Advanced technology company specializing in quantum computing, high-performance computing, satellite communication, and space technology applications.");
        company12.setIndustry("Advanced Technology");
        company12.setLocation("Hyderabad");
        company12.setYearEstablished(2014);
        company12.setContactEmail("info@quantumcs.com");
        company12.setWebsite("www.quantumcs.com");
        company12.setCategories(List.of("Technology"));
        company12.setAnnualRevenue(145000000.00);
        company12.setEmployeeCount(620);
        company12.setCertifications(List.of("ISO 9001", "ISO 27001", "Defense Technology Certification"));
        companyRepository.save(company12);

        // Infrastructure Sector Companies
        Company company13 = new Company();
        company13.setName("UrbanDev Infrastructure");
        company13.setDescription("Smart city infrastructure development company with expertise in urban planning, water treatment plants, waste management systems, and sustainable city solutions.");
        company13.setIndustry("Urban Infrastructure");
        company13.setLocation("Mumbai");
        company13.setYearEstablished(2005);
        company13.setContactEmail("contact@urbandev.com");
        company13.setWebsite("www.urbandev.com");
        company13.setCategories(List.of("Infrastructure", "Construction"));
        company13.setAnnualRevenue(310000000.00);
        company13.setEmployeeCount(2100);
        company13.setCertifications(List.of("ISO 9001", "ISO 14001", "LEED Certification"));
        companyRepository.save(company13);

        Company company14 = new Company();
        company14.setName("Coastal Development Corp");
        company14.setDescription("Specialized in coastal infrastructure, port development, marine construction, and waterfront projects with environmental sustainability focus.");
        company14.setIndustry("Marine Infrastructure");
        company14.setLocation("Kochi");
        company14.setYearEstablished(2008);
        company14.setContactEmail("info@coastaldev.com");
        company14.setWebsite("www.coastaldev.com");
        company14.setCategories(List.of("Infrastructure", "Transportation"));
        company14.setAnnualRevenue(195000000.00);
        company14.setEmployeeCount(1150);
        company14.setCertifications(List.of("ISO 9001", "ISO 45001", "Marine Safety Certification"));
        companyRepository.save(company14);

        // Manufacturing Sector Companies
        Company company15 = new Company();
        company15.setName("AutoMotive Manufacturing Ltd");
        company15.setDescription("Leading automotive and electronics manufacturing company with expertise in production facilities, assembly lines, industrial automation, and quality control systems.");
        company15.setIndustry("Manufacturing");
        company15.setLocation("Chennai");
        company15.setYearEstablished(2004);
        company15.setContactEmail("contact@automotive-mfg.com");
        company15.setWebsite("www.automotive-mfg.com");
        company15.setCategories(List.of("Manufacturing", "Technology"));
        company15.setAnnualRevenue(425000000.00);
        company15.setEmployeeCount(3200);
        company15.setCertifications(List.of("ISO 9001", "ISO 14001", "IATF 16949"));
        companyRepository.save(company15);

        Company company16 = new Company();
        company16.setName("Industrial Automation Systems");
        company16.setDescription("Industrial automation and robotics company providing smart manufacturing solutions, IoT integration, production line automation, and Industry 4.0 implementations.");
        company16.setIndustry("Industrial Automation");
        company16.setLocation("Pune");
        company16.setYearEstablished(2011);
        company16.setContactEmail("info@industrial-automation.com");
        company16.setWebsite("www.industrial-automation.com");
        company16.setCategories(List.of("Manufacturing", "Technology"));
        company16.setAnnualRevenue(168000000.00);
        company16.setEmployeeCount(890);
        company16.setCertifications(List.of("ISO 9001", "ISO 27001", "Robotics Safety Certification"));
        companyRepository.save(company16);

        Company company17 = new Company();
        company17.setName("Textile Manufacturing Solutions");
        company17.setDescription("Modern textile manufacturing company with sustainable production practices, advanced machinery, and expertise in large-scale textile production facilities.");
        company17.setIndustry("Textile Manufacturing");
        company17.setLocation("Surat");
        company17.setYearEstablished(2006);
        company17.setContactEmail("contact@textile-mfg.com");
        company17.setWebsite("www.textile-mfg.com");
        company17.setCategories(List.of("Manufacturing"));
        company17.setAnnualRevenue(135000000.00);
        company17.setEmployeeCount(1850);
        company17.setCertifications(List.of("ISO 9001", "ISO 14001", "OEKO-TEX Certification"));
        companyRepository.save(company17);

        // Additional IT Services Company
        Company company18 = new Company();
        company18.setName("CyberSec Solutions");
        company18.setDescription("Cybersecurity and digital infrastructure company specializing in government security systems, data protection, cloud security, and secure communication networks.");
        company18.setIndustry("Cybersecurity");
        company18.setLocation("New Delhi");
        company18.setYearEstablished(2012);
        company18.setContactEmail("contact@cybersec.com");
        company18.setWebsite("www.cybersec.com");
        company18.setCategories(List.of("IT Services", "Technology"));
        company18.setAnnualRevenue(112000000.00);
        company18.setEmployeeCount(580);
        company18.setCertifications(List.of("ISO 27001", "ISO 27017", "CMMI Level 4"));
        companyRepository.save(company18);
        
        System.out.println("Initialized 18 companies successfully");
    }
}
