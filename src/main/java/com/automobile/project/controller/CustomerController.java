package com.automobile.project.controller;

import com.automobile.project.entity.Customer;
import com.automobile.project.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService service;

    // ==========================================
    // Add Customer
    // ==========================================
    @PostMapping
    public Customer add(@Valid @RequestBody Customer customer) {
        return service.save(customer);
    }

    // ==========================================
    // Get All Customers
    // ==========================================
    @GetMapping
    public List<Customer> getAll() {
        return service.getAll();
    }

    // ==========================================
    // Get Customer By ID
    // ==========================================
    @GetMapping("/{id}")
    public Customer getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // ==========================================
    // Update Customer
    // ==========================================
    @PutMapping("/{id}")
    public Customer update(@PathVariable Long id,
                           @Valid @RequestBody Customer customer) {

        return service.update(id, customer);
    }

    // ==========================================
    // Delete Customer
    // ==========================================
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.delete(id);
    }

}