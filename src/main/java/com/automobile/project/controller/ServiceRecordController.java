package com.automobile.project.controller;

import com.automobile.project.entity.ServiceRecord;
import com.automobile.project.service.ServiceRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/service-records")
@RequiredArgsConstructor
public class ServiceRecordController {

    private final ServiceRecordService service;

    // ==========================================
    // Add Service Record
    // ==========================================
    @PostMapping
    public ServiceRecord add(@RequestBody ServiceRecord record) {
        return service.save(record);
    }

    // ==========================================
    // Get All Service Records
    // ==========================================
    @GetMapping
    public List<ServiceRecord> getAll() {
        return service.getAll();
    }

    // ==========================================
    // Get Service Record By ID
    // ==========================================
    @GetMapping("/{id}")
    public ServiceRecord getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // ==========================================
    // Delete Service Record
    // ==========================================
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.delete(id);
    }

}