package com.automobile.project.controller;

import com.automobile.project.entity.Sale;
import com.automobile.project.service.SaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sale")
@RequiredArgsConstructor
public class SaleController {

    private final SaleService service;

    // ==========================================
    // Create Sale
    // ==========================================
    @PostMapping
    public Sale create(@RequestBody Sale sale) {
        return service.save(sale);
    }

    // ==========================================
    // Get All Sales
    // ==========================================
    @GetMapping
    public List<Sale> getAll() {
        return service.getAll();
    }

    // ==========================================
    // Get Sale By ID
    // ==========================================
    @GetMapping("/{id}")
    public Sale getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // ==========================================
    // Delete Sale
    // ==========================================
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.delete(id);
    }

}