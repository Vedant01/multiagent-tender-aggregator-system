package com.tenderaggregator.service;

import com.tenderaggregator.entity.Company;
import com.tenderaggregator.entity.Tender;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SimilarityMatchingService {

    /**
     * Calculate similarity score between a tender and a company
     * Score ranges from 0.0 to 1.0 (higher is better match)
     */
    public double calculateSimilarityScore(Tender tender, Company company) {
        double categoryScore = calculateCategoryScore(tender, company);
        double keywordScore = calculateKeywordScore(tender, company);
        double certificationScore = calculateCertificationScore(tender, company);
        double experienceScore = calculateExperienceScore(tender, company);
        double locationScore = calculateLocationScore(tender, company);
        
        // Weighted average of different factors
        double totalScore = (categoryScore * 0.35) +      // Category match is most important
                           (keywordScore * 0.25) +         // Keyword relevance
                           (certificationScore * 0.20) +   // Certifications
                           (experienceScore * 0.15) +      // Company experience
                           (locationScore * 0.05);         // Location proximity
        
        return totalScore;
    }

    /**
     * Get matching companies for a tender with similarity scores
     */
    public List<CompanyMatch> getMatchingCompanies(Tender tender, List<Company> allCompanies, double threshold) {
        return allCompanies.stream()
                .map(company -> new CompanyMatch(company, calculateSimilarityScore(tender, company)))
                .filter(match -> match.getScore() >= threshold)
                .sorted((a, b) -> Double.compare(b.getScore(), a.getScore()))
                .collect(Collectors.toList());
    }

    /**
     * Get matching tenders for a company with similarity scores
     */
    public List<TenderMatch> getMatchingTenders(Company company, List<Tender> allTenders, double threshold) {
        return allTenders.stream()
                .filter(tender -> "Open".equals(tender.getStatus())) // Only open tenders
                .map(tender -> new TenderMatch(tender, calculateSimilarityScore(tender, company)))
                .filter(match -> match.getScore() >= threshold)
                .sorted((a, b) -> Double.compare(b.getScore(), a.getScore()))
                .collect(Collectors.toList());
    }

    /**
     * Calculate category match score
     * Direct category match gets full score, related categories get partial score
     */
    private double calculateCategoryScore(Tender tender, Company company) {
        if (company.getCategories() == null || company.getCategories().isEmpty()) {
            return 0.0;
        }
        
        String tenderCategory = tender.getCategory();
        
        // Direct match
        if (company.getCategories().contains(tenderCategory)) {
            return 1.0;
        }
        
        // Check for related categories
        Map<String, List<String>> relatedCategories = getRelatedCategories();
        List<String> related = relatedCategories.getOrDefault(tenderCategory, Collections.emptyList());
        
        for (String companyCategory : company.getCategories()) {
            if (related.contains(companyCategory)) {
                return 0.6; // Partial match for related categories
            }
        }
        
        return 0.0;
    }

    /**
     * Calculate keyword similarity using Jaccard similarity
     */
    private double calculateKeywordScore(Tender tender, Company company) {
        Set<String> tenderKeywords = extractKeywords(tender);
        Set<String> companyKeywords = extractKeywords(company);
        
        if (tenderKeywords.isEmpty() || companyKeywords.isEmpty()) {
            return 0.0;
        }
        
        // Jaccard similarity: intersection / union
        Set<String> intersection = new HashSet<>(tenderKeywords);
        intersection.retainAll(companyKeywords);
        
        Set<String> union = new HashSet<>(tenderKeywords);
        union.addAll(companyKeywords);
        
        return (double) intersection.size() / union.size();
    }

    /**
     * Calculate certification match score
     */
    private double calculateCertificationScore(Tender tender, Company company) {
        if (company.getCertifications() == null || company.getCertifications().isEmpty()) {
            return 0.0;
        }
        
        String requirements = tender.getRequirements().toLowerCase();
        int matchCount = 0;
        int totalRequired = 0;
        
        // Common certifications to check
        List<String> commonCerts = Arrays.asList("iso 9001", "iso 27001", "iso 45001", "iso 14001", 
                                                  "iso 13485", "cmmi", "leed", "hipaa");
        
        for (String cert : commonCerts) {
            if (requirements.contains(cert)) {
                totalRequired++;
                // Check if company has this certification
                for (String companyCert : company.getCertifications()) {
                    if (companyCert.toLowerCase().contains(cert)) {
                        matchCount++;
                        break;
                    }
                }
            }
        }
        
        return totalRequired > 0 ? (double) matchCount / totalRequired : 0.5; // 0.5 if no specific certs required
    }

    /**
     * Calculate experience score based on company age and revenue
     */
    private double calculateExperienceScore(Tender tender, Company company) {
        int currentYear = java.time.Year.now().getValue();
        int companyAge = currentYear - company.getYearEstablished();
        
        String requirements = tender.getRequirements().toLowerCase();
        int requiredYears = extractRequiredYears(requirements);
        
        double ageScore = 0.0;
        if (requiredYears > 0) {
            ageScore = Math.min(1.0, (double) companyAge / requiredYears);
        } else {
            // If no specific requirement, score based on general experience
            ageScore = Math.min(1.0, companyAge / 10.0);
        }
        
        // Factor in company size (revenue and employees)
        double sizeScore = 0.0;
        if (company.getAnnualRevenue() > 50000000) sizeScore += 0.3;
        if (company.getAnnualRevenue() > 100000000) sizeScore += 0.2;
        if (company.getEmployeeCount() > 500) sizeScore += 0.3;
        if (company.getEmployeeCount() > 1000) sizeScore += 0.2;
        
        return (ageScore * 0.6) + (Math.min(1.0, sizeScore) * 0.4);
    }

    /**
     * Calculate location proximity score
     */
    private double calculateLocationScore(Tender tender, Company company) {
        String tenderLocation = tender.getLocation().toLowerCase();
        String companyLocation = company.getLocation().toLowerCase();
        
        // Exact match
        if (tenderLocation.equals(companyLocation)) {
            return 1.0;
        }
        
        // Pan India or Multiple Cities tenders are location-agnostic
        if (tenderLocation.contains("pan india") || tenderLocation.contains("multiple")) {
            return 0.8;
        }
        
        // Same state (simplified check)
        if (areSameState(tenderLocation, companyLocation)) {
            return 0.6;
        }
        
        return 0.3; // Different locations but still possible
    }

    /**
     * Extract keywords from tender
     */
    private Set<String> extractKeywords(Tender tender) {
        Set<String> keywords = new HashSet<>();
        
        // Add keywords from title, description, and category
        keywords.addAll(tokenize(tender.getTitle()));
        keywords.addAll(tokenize(tender.getDescription()));
        keywords.addAll(tokenize(tender.getCategory()));
        keywords.addAll(tokenize(tender.getRequirements()));
        
        // Remove common stop words
        keywords.removeAll(getStopWords());
        
        return keywords;
    }

    /**
     * Extract keywords from company
     */
    private Set<String> extractKeywords(Company company) {
        Set<String> keywords = new HashSet<>();
        
        keywords.addAll(tokenize(company.getName()));
        keywords.addAll(tokenize(company.getDescription()));
        keywords.addAll(tokenize(company.getIndustry()));
        
        if (company.getCategories() != null) {
            company.getCategories().forEach(cat -> keywords.addAll(tokenize(cat)));
        }
        
        if (company.getCertifications() != null) {
            company.getCertifications().forEach(cert -> keywords.addAll(tokenize(cert)));
        }
        
        keywords.removeAll(getStopWords());
        
        return keywords;
    }

    /**
     * Tokenize text into words
     */
    private Set<String> tokenize(String text) {
        if (text == null) return Collections.emptySet();
        
        return Arrays.stream(text.toLowerCase()
                .replaceAll("[^a-z0-9\\s]", " ")
                .split("\\s+"))
                .filter(word -> word.length() > 2)
                .collect(Collectors.toSet());
    }

    /**
     * Get common stop words
     */
    private Set<String> getStopWords() {
        return new HashSet<>(Arrays.asList(
            "the", "and", "for", "with", "from", "this", "that", "will", "are", "has",
            "have", "been", "was", "were", "can", "may", "shall", "should", "would"
        ));
    }

    /**
     * Extract required years of experience from requirements
     */
    private int extractRequiredYears(String requirements) {
        // Look for patterns like "5+ years", "10 years", etc.
        String[] words = requirements.split("\\s+");
        for (int i = 0; i < words.length - 1; i++) {
            if (words[i + 1].contains("year")) {
                try {
                    String numStr = words[i].replaceAll("[^0-9]", "");
                    if (!numStr.isEmpty()) {
                        return Integer.parseInt(numStr);
                    }
                } catch (NumberFormatException e) {
                    // Continue searching
                }
            }
        }
        return 0;
    }

    /**
     * Check if two locations are in the same state (simplified)
     */
    private boolean areSameState(String loc1, String loc2) {
        Map<String, List<String>> stateCities = new HashMap<>();
        stateCities.put("maharashtra", Arrays.asList("mumbai", "pune", "nagpur", "nashik"));
        stateCities.put("karnataka", Arrays.asList("bangalore", "mysore", "mangalore"));
        stateCities.put("tamil nadu", Arrays.asList("chennai", "coimbatore", "madurai"));
        stateCities.put("delhi", Arrays.asList("new delhi", "delhi"));
        stateCities.put("telangana", Arrays.asList("hyderabad", "warangal"));
        stateCities.put("west bengal", Arrays.asList("kolkata", "howrah"));
        
        for (List<String> cities : stateCities.values()) {
            boolean loc1InState = cities.stream().anyMatch(loc1::contains);
            boolean loc2InState = cities.stream().anyMatch(loc2::contains);
            if (loc1InState && loc2InState) {
                return true;
            }
        }
        
        return false;
    }

    /**
     * Get related categories mapping
     */
    private Map<String, List<String>> getRelatedCategories() {
        Map<String, List<String>> related = new HashMap<>();
        
        related.put("Healthcare", Arrays.asList("IT Services", "Construction", "Technology"));
        related.put("IT Services", Arrays.asList("Technology", "Healthcare", "Education"));
        related.put("Construction", Arrays.asList("Infrastructure", "Healthcare", "Education", "Transportation"));
        related.put("Education", Arrays.asList("IT Services", "Construction", "Technology"));
        related.put("Transportation", Arrays.asList("Construction", "Technology", "Infrastructure"));
        related.put("Energy", Arrays.asList("Technology", "Infrastructure", "Manufacturing"));
        related.put("Agriculture", Arrays.asList("Technology", "Infrastructure"));
        related.put("Technology", Arrays.asList("IT Services", "Manufacturing", "Agriculture"));
        related.put("Infrastructure", Arrays.asList("Construction", "Energy", "Transportation"));
        related.put("Manufacturing", Arrays.asList("Technology", "Infrastructure"));
        
        return related;
    }

    /**
     * Inner class to hold company match results
     */
    public static class CompanyMatch {
        private final Company company;
        private final double score;

        public CompanyMatch(Company company, double score) {
            this.company = company;
            this.score = score;
        }

        public Company getCompany() {
            return company;
        }

        public double getScore() {
            return score;
        }
    }

    /**
     * Inner class to hold tender match results
     */
    public static class TenderMatch {
        private final Tender tender;
        private final double score;

        public TenderMatch(Tender tender, double score) {
            this.tender = tender;
            this.score = score;
        }

        public Tender getTender() {
            return tender;
        }

        public double getScore() {
            return score;
        }
    }
}
