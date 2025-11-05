package com.tenderaggregator.service;

import com.tenderaggregator.entity.Tender;
import com.tenderaggregator.repository.TenderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TenderService {

    private final TenderRepository tenderRepository;

    @Autowired
    public TenderService(TenderRepository tenderRepository) {
        this.tenderRepository = tenderRepository;
    }

    public List<Tender> getAllTenders() {
        return tenderRepository.findAll();
    }

    public Optional<Tender> getTenderById(Long id) {
        return tenderRepository.findById(id);
    }

    public Tender createTender(Tender tender) {
        return tenderRepository.save(tender);
    }

    public Tender updateTender(Long id, Tender tenderDetails) {
        return tenderRepository.findById(id).map(tender -> {
            tender.setTitle(tenderDetails.getTitle());
            tender.setDescription(tenderDetails.getDescription());
            tender.setGovernmentDepartment(tenderDetails.getGovernmentDepartment());
            tender.setCategory(tenderDetails.getCategory());
            tender.setEstimatedValue(tenderDetails.getEstimatedValue());
            tender.setDeadline(tenderDetails.getDeadline());
            tender.setStatus(tenderDetails.getStatus());
            tender.setRequirements(tenderDetails.getRequirements());
            tender.setLocation(tenderDetails.getLocation());
            return tenderRepository.save(tender);
        }).orElseThrow(() -> new RuntimeException("Tender not found with id " + id));
    }

    public void deleteTender(Long id) {
        tenderRepository.deleteById(id);
    }

    public List<Tender> getTendersByCategory(String category) {
        return tenderRepository.findAll().stream()
                .filter(tender -> category.equalsIgnoreCase(tender.getCategory()))
                .toList();
    }
}
