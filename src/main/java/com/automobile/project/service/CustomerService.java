package com.automobile.project.service;

import com.automobile.project.entity.Customer;
import com.automobile.project.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;

    // Save Customer
    public Customer save(Customer customer) {

        if (repository.existsByEmail(customer.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        if (repository.existsByPhone(customer.getPhone())) {
            throw new RuntimeException("Phone number already exists");
        }

        return repository.save(customer);
    }

    // Get All Customers
    public List<Customer> getAll() {
        return repository.findAll();
    }

    // Get Customer By ID
    public Customer getById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found with ID : " + id));

    }

    // Update Customer
    public Customer update(Long id, Customer customer) {

        Customer existingCustomer = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found with ID : " + id));

        existingCustomer.setName(customer.getName());
        existingCustomer.setPhone(customer.getPhone());
        existingCustomer.setEmail(customer.getEmail());
        existingCustomer.setAddress(customer.getAddress());

        return repository.save(existingCustomer);
    }

    // Delete Customer
    public String delete(Long id) {

        Customer customer = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found with ID : " + id));

        repository.delete(customer);

        return "Customer deleted successfully";
    }

}