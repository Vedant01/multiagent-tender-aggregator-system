package com.tenderaggregator.repository;

import com.tenderaggregator.entity.Tender;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TenderRepository {
    private final Map<Long, Tender> tenderMap = new HashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    public Tender save(Tender tender) {
        if (tender.getId() == null) {
            tender.setId(counter.getAndIncrement());
        }
        tenderMap.put(tender.getId(), tender);
        return tender;
    }

    public Optional<Tender> findById(Long id) {
        return Optional.ofNullable(tenderMap.get(id));
    }

    public List<Tender> findAll() {
        return new ArrayList<>(tenderMap.values());
    }

    public void deleteById(Long id) {
        tenderMap.remove(id);
    }

    public void saveAll(List<Tender> tenders) {
        tenders.forEach(this::save);
    }
}
