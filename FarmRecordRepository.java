package com.krishi.intelligence.repository;

import com.krishi.intelligence.model.FarmRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FarmRecordRepository extends JpaRepository<FarmRecord, Long> {
    List<FarmRecord> findTop8ByOrderByIdDesc();
}
