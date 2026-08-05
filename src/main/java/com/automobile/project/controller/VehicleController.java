package com.automobile.project.controller;

import com.automobile.project.entity.Vehicle;
import com.automobile.project.service.VehicleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicle")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService service;

    // ==========================================
    // Add Vehicle
    // ==========================================
    @PostMapping
    public Vehicle add(@Valid @RequestBody Vehicle vehicle) {
        return service.save(vehicle);
    }

    // ==========================================
    // Get All Vehicles
    // ==========================================
    @GetMapping
    public List<Vehicle> getAll() {
        return service.getAll();
    }

    // ==========================================
    // Get Vehicle By ID
    // ==========================================
    @GetMapping("/id/{id}")
    public Vehicle getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // ==========================================
    // Get Vehicle By Model
    // ==========================================
    @GetMapping("/model/{model}")
    public Vehicle getByModel(@PathVariable String model) {
        return service.getByModel(model);
    }

    // ==========================================
    // Update Vehicle
    // ==========================================
    @PutMapping("/{id}")
    public Vehicle update(@PathVariable Long id,
                          @Valid @RequestBody Vehicle vehicle) {

        return service.update(id, vehicle);
    }

    // ==========================================
    // Delete Vehicle By ID or Model
    // ==========================================
    @DeleteMapping("/{input}")
    public String delete(@PathVariable String input) {

        return service.deleteByIdOrModel(input);
    }

}