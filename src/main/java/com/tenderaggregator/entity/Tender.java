package com.tenderaggregator.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "tenders")
@Data
public class Tender {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String title;
    
    @Column(length = 2000)
    private String description;
    
    private String governmentDepartment;
    private String category;
    private double estimatedValue;
    private LocalDate publishDate;
    private LocalDate deadline;
    private String status; // Open, Closed, Awarded
    
    @Column(length = 1000)
    private String requirements;
    
    private String location;
}
