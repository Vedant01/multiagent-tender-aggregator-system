package com.tenderaggregator.service;

import com.tenderaggregator.entity.Tender;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class CsvLoaderService {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public List<Tender> loadTendersFromCsv(String filename) {
        List<Tender> tenders = new ArrayList<>();
        
        try {
            ClassPathResource resource = new ClassPathResource(filename);
            BufferedReader reader = new BufferedReader(new InputStreamReader(resource.getInputStream()));
            
            // Skip header
            String line = reader.readLine();
            
            while ((line = reader.readLine()) != null) {
                String[] fields = parseCsvLine(line);
                
                if (fields.length >= 11) {
                    Tender tender = new Tender();
                    tender.setTitle(fields[0]);
                    tender.setDescription(fields[1]);
                    tender.setGovernmentDepartment(fields[2]);
                    tender.setCategory(fields[3]);
                    tender.setEstimatedValue(parseDouble(fields[4]));
                    tender.setPublishDate(parseDate(fields[5]));
                    tender.setDeadline(parseDate(fields[6]));
                    tender.setStatus(fields[7]);
                    tender.setRequirements(fields[8]);
                    tender.setLocation(fields[9]);
                    // keywords field (fields[10]) is not stored in entity but used for matching
                    
                    tenders.add(tender);
                }
            }
            
            reader.close();
        } catch (Exception e) {
            System.err.println("Error loading tenders from CSV: " + e.getMessage());
            e.printStackTrace();
        }
        
        return tenders;
    }

    private String[] parseCsvLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean inQuotes = false;
        
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                fields.add(field.toString().trim());
                field = new StringBuilder();
            } else {
                field.append(c);
            }
        }
        
        fields.add(field.toString().trim());
        
        return fields.toArray(new String[0]);
    }

    private double parseDouble(String value) {
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private LocalDate parseDate(String value) {
        try {
            return LocalDate.parse(value, DATE_FORMATTER);
        } catch (Exception e) {
            return LocalDate.now();
        }
    }
}
