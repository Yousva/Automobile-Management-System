package com.automobile.project.service;

import com.automobile.project.entity.Customer;
import com.automobile.project.entity.ServiceRecord;
import com.automobile.project.entity.Vehicle;
import com.automobile.project.repository.CustomerRepository;
import com.automobile.project.repository.ServiceRecordRepository;
import com.automobile.project.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ServiceRecordService {

    private final ServiceRecordRepository serviceRecordRepository;

    private final VehicleRepository vehicleRepository;

    private final CustomerRepository customerRepository;

    // ==========================================
    // Save Service Record
    // ==========================================
    public ServiceRecord save(ServiceRecord record) {

        Vehicle vehicle = vehicleRepository.findById(
                        record.getVehicle().getId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Vehicle not found with ID : "
                                        + record.getVehicle().getId()));

        Customer customer = customerRepository.findById(
                        record.getCustomer().getId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Customer not found with ID : "
                                        + record.getCustomer().getId()));

        if (record.getServiceDate() == null) {
            record.setServiceDate(LocalDate.now());
        }

        record.setVehicle(vehicle);
        record.setCustomer(customer);

        return serviceRecordRepository.save(record);
    }

    // ==========================================
    // Get All Service Records
    // ==========================================
    public List<ServiceRecord> getAll() {
        return serviceRecordRepository.findAll();
    }

    // ==========================================
    // Get Service Record By ID
    // ==========================================
    public ServiceRecord getById(Long id) {

        return serviceRecordRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Service record not found with ID : " + id));
    }

    // ==========================================
    // Delete Service Record
    // ==========================================
    public String delete(Long id) {

        ServiceRecord record = serviceRecordRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Service record not found with ID : " + id));

        serviceRecordRepository.delete(record);

        return "Service record deleted successfully.";
    }

}