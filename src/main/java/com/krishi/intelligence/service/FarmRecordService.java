package com.krishi.intelligence.service;

import com.krishi.intelligence.model.FarmRecord;
import com.krishi.intelligence.repository.FarmRecordRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
public class FarmRecordService {
    private final FarmRecordRepository repository;
    public FarmRecordService(FarmRecordRepository repository) { this.repository = repository; }

    public List<FarmRecord> findAll() { return repository.findAll(); }
    public List<FarmRecord> recent() { return repository.findTop8ByOrderByIdDesc(); }
    public FarmRecord save(FarmRecord record) { return repository.save(record); }
    public void delete(Long id) { repository.deleteById(id); }

    public Map<String, Object> summary() {
        List<FarmRecord> records = repository.findAll();
        BigDecimal cost = records.stream().map(r -> safe(r.getEstimatedCost())).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal revenue = records.stream().map(r -> safe(r.getEstimatedRevenue())).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal acres = records.stream().map(r -> safe(r.getLandAcres())).reduce(BigDecimal.ZERO, BigDecimal::add);
        return Map.of("totalFarms", records.size(), "totalAcres", acres, "estimatedCost", cost,
                "estimatedRevenue", revenue, "estimatedProfit", revenue.subtract(cost));
    }
    private BigDecimal safe(BigDecimal value) { return value == null ? BigDecimal.ZERO : value; }
}
