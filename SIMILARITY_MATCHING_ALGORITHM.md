# Similarity Matching Algorithm Documentation

## Overview

The Multi-agent Tender Aggregator System uses a sophisticated **multi-factor similarity matching algorithm** to intelligently match government tenders with suitable companies. The algorithm calculates a similarity score between 0.0 and 1.0 (higher is better) based on multiple weighted factors.

## Algorithm Components

### 1. **Category Matching (Weight: 35%)**
The most important factor in matching tenders to companies.

- **Direct Match (Score: 1.0)**: Company's categories include the tender's category
- **Related Categories (Score: 0.6)**: Company works in related fields
- **No Match (Score: 0.0)**: No category overlap

**Related Categories Mapping:**
- Healthcare ↔ IT Services, Construction, Technology
- IT Services ↔ Technology, Healthcare, Education
- Construction ↔ Infrastructure, Healthcare, Education, Transportation
- Energy ↔ Technology, Infrastructure, Manufacturing
- And more...

### 2. **Keyword Similarity (Weight: 25%)**
Uses **Jaccard Similarity** to compare keywords from tender and company descriptions.

**Formula:**
```
Jaccard Similarity = |Intersection| / |Union|
```

**Process:**
1. Extract keywords from tender (title, description, requirements, category)
2. Extract keywords from company (name, description, industry, categories, certifications)
3. Tokenize and normalize (lowercase, remove punctuation)
4. Remove stop words ("the", "and", "for", etc.)
5. Calculate Jaccard similarity coefficient

**Example:**
- Tender keywords: {hospital, construction, healthcare, medical, infrastructure}
- Company keywords: {construction, healthcare, hospital, building, medical}
- Intersection: {hospital, construction, healthcare, medical} = 4
- Union: {hospital, construction, healthcare, medical, infrastructure, building} = 6
- Score: 4/6 = 0.67

### 3. **Certification Matching (Weight: 20%)**
Matches required certifications with company certifications.

**Common Certifications Checked:**
- ISO 9001 (Quality Management)
- ISO 27001 (Information Security)
- ISO 45001 (Occupational Health & Safety)
- ISO 14001 (Environmental Management)
- ISO 13485 (Medical Devices)
- CMMI (Capability Maturity Model Integration)
- LEED (Green Building)
- HIPAA (Healthcare Privacy)

**Scoring:**
```
Score = (Matched Certifications) / (Required Certifications)
```

If no specific certifications are required, a default score of 0.5 is assigned.

### 4. **Experience Score (Weight: 15%)**
Evaluates company experience based on age, revenue, and employee count.

**Components:**
- **Age Score (60% of experience score)**:
  - Extracts required years from tender requirements
  - Compares company age with requirement
  - Formula: `min(1.0, company_age / required_years)`

- **Size Score (40% of experience score)**:
  - Revenue > ₹5 crores: +0.3
  - Revenue > ₹10 crores: +0.2 additional
  - Employees > 500: +0.3
  - Employees > 1000: +0.2 additional

**Example:**
- Tender requires: "10+ years experience"
- Company established: 2005 (19 years old)
- Age Score: min(1.0, 19/10) = 1.0
- Revenue: ₹15 crores → +0.5
- Employees: 1200 → +0.5
- Size Score: 1.0
- Final Experience Score: (1.0 × 0.6) + (1.0 × 0.4) = 1.0

### 5. **Location Proximity (Weight: 5%)**
Considers geographical proximity between tender and company.

**Scoring:**
- **Exact Match**: 1.0 (same city)
- **Pan India/Multiple Cities**: 0.8 (location-agnostic tenders)
- **Same State**: 0.6 (e.g., Mumbai and Pune both in Maharashtra)
- **Different Locations**: 0.3 (still possible to participate)

## Final Score Calculation

```
Total Score = (Category Score × 0.35) +
              (Keyword Score × 0.25) +
              (Certification Score × 0.20) +
              (Experience Score × 0.15) +
              (Location Score × 0.05)
```

## Matching Threshold

- **Default Threshold**: 0.3 (30%)
- Companies/Tenders with scores ≥ 0.3 are considered relevant matches
- Results are sorted by score in descending order

## Example Calculation

**Tender**: "Construction of Multi-Specialty Hospital"
- Category: Healthcare
- Keywords: hospital, construction, healthcare, medical
- Requirements: ISO 9001, 10+ years experience
- Location: New Delhi

**Company**: "InfraBuild Solutions"
- Categories: Healthcare, Construction
- Keywords: construction, healthcare, hospital, building, medical, infrastructure
- Certifications: ISO 9001, ISO 45001
- Established: 2005 (19 years)
- Location: Mumbai
- Revenue: ₹15 crores
- Employees: 1200

**Score Breakdown:**
1. Category: 1.0 (direct match: Healthcare)
2. Keywords: 0.67 (Jaccard similarity)
3. Certifications: 1.0 (has ISO 9001)
4. Experience: 1.0 (19 years > 10 years, large company)
5. Location: 0.6 (different cities, same region)

**Final Score:**
```
(1.0 × 0.35) + (0.67 × 0.25) + (1.0 × 0.20) + (1.0 × 0.15) + (0.6 × 0.05)
= 0.35 + 0.1675 + 0.20 + 0.15 + 0.03
= 0.8975 (89.75% match)
```

## Dataset

### Tender Dataset
- **Size**: 150+ tenders
- **Categories**: 10 (Healthcare, IT Services, Construction, Education, Transportation, Energy, Agriculture, Technology, Infrastructure, Manufacturing)
- **Format**: CSV with fields:
  - title, description, governmentDepartment, category
  - estimatedValue, publishDate, deadline, status
  - requirements, location, keywords

### Company Dataset
- **Size**: 6 sample companies (expandable)
- **Diverse**: Covering multiple categories and specializations
- **Realistic**: Based on actual Indian company profiles

## API Response Format

### Matching Companies for Tender
```json
{
  "tender": { /* tender object */ },
  "matchingCompanies": [
    {
      "company": { /* company object */ },
      "similarityScore": 0.90,
      "matchPercentage": 90
    }
  ],
  "totalMatches": 5
}
```

### Matching Tenders for Company
```json
{
  "company": { /* company object */ },
  "matchingTenders": [
    {
      "tender": { /* tender object */ },
      "similarityScore": 0.85,
      "matchPercentage": 85
    }
  ],
  "totalMatches": 12
}
```

## Algorithm Advantages

1. **Multi-Factor Analysis**: Considers multiple dimensions of compatibility
2. **Weighted Scoring**: Prioritizes important factors (category > keywords > certifications)
3. **Flexible**: Adjustable weights and thresholds
4. **Scalable**: Efficient for large datasets
5. **Explainable**: Clear breakdown of how scores are calculated
6. **Realistic**: Based on actual tender evaluation criteria

## Future Enhancements

1. **Machine Learning**: Train on historical tender awards
2. **Semantic Similarity**: Use NLP models for better keyword matching
3. **Company Performance**: Factor in past tender success rates
4. **Financial Capacity**: Match tender value with company revenue
5. **Collaborative Filtering**: Learn from similar company-tender matches
6. **Real-time Updates**: Dynamic scoring based on market conditions

## Technical Implementation

- **Language**: Java 17
- **Framework**: Spring Boot 3.1.0
- **Service**: `SimilarityMatchingService.java`
- **Algorithm Complexity**: O(n) for each comparison
- **Performance**: Handles 150+ tenders × 6+ companies efficiently

## Usage

```java
// Get matching companies for a tender
List<CompanyMatch> matches = similarityMatchingService
    .getMatchingCompanies(tender, allCompanies, 0.3);

// Get matching tenders for a company
List<TenderMatch> matches = similarityMatchingService
    .getMatchingTenders(company, allTenders, 0.3);
```

## Conclusion

This similarity matching algorithm provides an intelligent, multi-dimensional approach to matching government tenders with suitable companies, significantly improving the efficiency of the tender discovery and bidding process.
