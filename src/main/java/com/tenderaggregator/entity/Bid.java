package com.tenderaggregator.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Bid {
    private Long id;
    private Long tenderId;
    private Long companyId;
    private double bidAmount;
    private String proposal;
    private LocalDateTime submissionDate;
    private String status; // Submitted, Under Review, Shortlisted, Rejected
    private String notes;
    private int rating; // 1-5 rating for the bid
}
