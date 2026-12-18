package com.krishi.intelligence.controller;

import com.krishi.intelligence.model.FarmRecord;
import com.krishi.intelligence.service.FarmRecordService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/farms")
public class FarmRecordController {
    private final FarmRecordService service;
    public FarmRecordController(FarmRecordService service) { this.service = service; }

    @GetMapping public List<FarmRecord> all() { return service.findAll(); }
    @GetMapping("/{id}") public FarmRecord one(@PathVariable Long id) {
        return service.findAll().stream().filter(r -> r.getId().equals(id)).findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Farm record not found"));
    }
    @PostMapping public FarmRecord create(@Valid @RequestBody FarmRecord record) { return service.save(record); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
    @GetMapping("/summary") public Map<String, Object> summary() { return service.summary(); }
}
