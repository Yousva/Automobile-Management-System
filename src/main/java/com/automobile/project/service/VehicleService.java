package com.automobile.project.service;

import com.automobile.project.entity.Vehicle;
import com.automobile.project.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository repository;

    // ==============================
    // Save Vehicle
    // ==============================
    public Vehicle save(Vehicle vehicle) {

        if (repository.existsByModel(vehicle.getModel())) {
            throw new RuntimeException("Vehicle model already exists.");
        }

        if (vehicle.getPrice() == null || vehicle.getPrice() < 100000) {
            throw new RuntimeException("Vehicle price must be at least ₹100000.");
        }

        if (vehicle.getReadyStock() == null || vehicle.getReadyStock() < 0) {
            throw new RuntimeException("Ready stock cannot be negative.");
        }

        if (vehicle.getReadyStock() == 0) {
            vehicle.setAvailability("SOLD");
        } else {
            if (vehicle.getAvailability() == null ||
                    vehicle.getAvailability().isBlank()) {
                vehicle.setAvailability("AVAILABLE");
            }

            String availability = vehicle.getAvailability().toUpperCase();

            if (!availability.equals("AVAILABLE")
                    && !availability.equals("LIMITED")
                    && !availability.equals("SOLD")) {

                throw new RuntimeException(
                        "Availability must be AVAILABLE, LIMITED or SOLD.");
            }

            vehicle.setAvailability(availability);
        }

        return repository.save(vehicle);
    }

    // ==============================
    // Get All Vehicles
    // ==============================
    public List<Vehicle> getAll() {
        return repository.findAll();
    }

    // ==============================
    // Get Vehicle By ID
    // ==============================
    public Vehicle getById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Vehicle not found with ID : " + id));

    }

    // ==============================
    // Get Vehicle By Model
    // ==============================
    public Vehicle getByModel(String model) {

        return repository.findByModel(model)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Vehicle not found with Model : " + model));

    }

    // ==============================
    // Update Vehicle
    // ==============================
    public Vehicle update(Long id, Vehicle vehicle) {

        Vehicle existingVehicle = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Vehicle not found with ID : " + id));

        existingVehicle.setBrand(vehicle.getBrand());
        existingVehicle.setModel(vehicle.getModel());
        existingVehicle.setPrice(vehicle.getPrice());
        existingVehicle.setFuelType(vehicle.getFuelType());
        existingVehicle.setAvailability(vehicle.getAvailability());
        existingVehicle.setReadyStock(vehicle.getReadyStock());

        return repository.save(existingVehicle);

    }

    // ==============================
    // Delete By ID or Model
    // ==============================
    public String deleteByIdOrModel(String input) {

        if (input.matches("\\d+")) {

            Long id = Long.parseLong(input);

            Vehicle vehicle = repository.findById(id)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Vehicle not found with ID : " + id));

            repository.delete(vehicle);

            return "Vehicle deleted successfully.";

        }

        Vehicle vehicle = repository.findByModel(input)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Vehicle not found with Model : " + input));

        repository.delete(vehicle);

        return "Vehicle deleted successfully.";
    }

}