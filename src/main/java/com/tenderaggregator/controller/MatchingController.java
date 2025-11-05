package com.tenderaggregator.controller;

import com.tenderaggregator.entity.Company;
import com.tenderaggregator.entity.Tender;
import com.tenderaggregator.service.CompanyService;
import com.tenderaggregator.service.TenderService;
import com.tenderaggregator.service.SimilarityMatchingService;
import com.tenderaggregator.service.SimilarityMatchingService.CompanyMatch;
import com.tenderaggregator.service.SimilarityMatchingService.TenderMatch;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/matching")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:5174"})
public class MatchingController {

    private final TenderService tenderService;
    private final CompanyService companyService;
    private final SimilarityMatchingService similarityMatchingService;

    public MatchingController(TenderService tenderService, CompanyService companyService, 
                            SimilarityMatchingService similarityMatchingService) {
        this.tenderService = tenderService;
        this.companyService = companyService;
        this.similarityMatchingService = similarityMatchingService;
    }

    @GetMapping("/tender/{tenderId}")
    public ResponseEntity<Map<String, Object>> getMatchingCompaniesForTender(@PathVariable Long tenderId) {
        return tenderService.getTenderById(tenderId)
                .map(tender -> {
                    List<Company> allCompanies = companyService.getAllCompanies();
                    List<CompanyMatch> matches = similarityMatchingService.getMatchingCompanies(
                        tender, allCompanies, 0.3); // 0.3 threshold for relevance
                    
                    List<Map<String, Object>> matchingCompanies = matches.stream()
                        .map(match -> {
                            Map<String, Object> companyData = new HashMap<>();
                            companyData.put("company", match.getCompany());
                            companyData.put("similarityScore", Math.round(match.getScore() * 100.0) / 100.0);
                            companyData.put("matchPercentage", Math.round(match.getScore() * 100));
                            return companyData;
                        })
                        .collect(Collectors.toList());
                    
                    Map<String, Object> response = new HashMap<>();
                    response.put("tender", tender);
                    response.put("matchingCompanies", matchingCompanies);
                    response.put("totalMatches", matchingCompanies.size());
                    return ResponseEntity.ok(response);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/company/{companyId}")
    public ResponseEntity<Map<String, Object>> getMatchingTendersForCompany(@PathVariable Long companyId) {
        return companyService.getCompanyById(companyId)
                .map(company -> {
                    List<Tender> allTenders = tenderService.getAllTenders();
                    List<TenderMatch> matches = similarityMatchingService.getMatchingTenders(
                        company, allTenders, 0.3); // 0.3 threshold for relevance
                    
                    List<Map<String, Object>> matchingTenders = matches.stream()
                        .map(match -> {
                            Map<String, Object> tenderData = new HashMap<>();
                            tenderData.put("tender", match.getTender());
                            tenderData.put("similarityScore", Math.round(match.getScore() * 100.0) / 100.0);
                            tenderData.put("matchPercentage", Math.round(match.getScore() * 100));
                            return tenderData;
                        })
                        .collect(Collectors.toList());
                    
                    Map<String, Object> response = new HashMap<>();
                    response.put("company", company);
                    response.put("matchingTenders", matchingTenders);
                    response.put("totalMatches", matchingTenders.size());
                    return ResponseEntity.ok(response);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
