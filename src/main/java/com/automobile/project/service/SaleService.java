package com.automobile.project.service;

import com.automobile.project.entity.Customer;
import com.automobile.project.entity.Sale;
import com.automobile.project.entity.Vehicle;
import com.automobile.project.repository.CustomerRepository;
import com.automobile.project.repository.SaleRepository;
import com.automobile.project.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class SaleService {

    private final SaleRepository saleRepository;

    private final VehicleRepository vehicleRepository;

    private final CustomerRepository customerRepository;

    // ==========================================
    // Create Sale
    // ==========================================
    public Sale save(Sale sale) {

        Vehicle vehicle = vehicleRepository.findById(
                        sale.getVehicle().getId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Vehicle not found with ID : "
                                        + sale.getVehicle().getId()));

        Customer customer = customerRepository.findById(
                        sale.getCustomer().getId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Customer not found with ID : "
                                        + sale.getCustomer().getId()));

        if (vehicle.getReadyStock() == null
                || vehicle.getReadyStock() <= 0) {

            throw new RuntimeException("Vehicle is out of stock.");
        }

        // Reduce Stock
        vehicle.setReadyStock(vehicle.getReadyStock() - 1);

        // Update Availability
        if (vehicle.getReadyStock() == 0) {

            vehicle.setAvailability("SOLD");

        } else if (vehicle.getReadyStock() <= 5) {

            vehicle.setAvailability("LIMITED");

        } else {

            vehicle.setAvailability("AVAILABLE");
        }

        vehicleRepository.save(vehicle);

        sale.setVehicle(vehicle);
        sale.setCustomer(customer);
        sale.setSaleDate(LocalDate.now());

        return saleRepository.save(sale);
    }

    // ==========================================
    // Get All Sales
    // ==========================================
    public List<Sale> getAll() {
        return saleRepository.findAll();
    }

    // ==========================================
    // Get Sale By ID
    // ==========================================
    public Sale getById(Long id) {

        return saleRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Sale not found with ID : " + id));
    }

    // ==========================================
    // Delete Sale
    // ==========================================
    public String delete(Long id) {

        Sale sale = saleRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Sale not found with ID : " + id));

        Vehicle vehicle = sale.getVehicle();

        vehicle.setReadyStock(vehicle.getReadyStock() + 1);

        if (vehicle.getReadyStock() > 5) {

            vehicle.setAvailability("AVAILABLE");

        } else {

            vehicle.setAvailability("LIMITED");
        }

        vehicleRepository.save(vehicle);

        saleRepository.delete(sale);

        return "Sale deleted successfully.";
    }

}