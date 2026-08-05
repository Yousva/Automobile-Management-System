package com.automobile.project.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name="vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String brand;

    @Column(nullable=false,unique=true)
    private String model;

    @NotNull
    @Column(nullable=false)
    private Double price;

    @NotBlank
    private String fuelType;

    @Column(nullable=false)
    private String availability;

    @NotNull
    private Integer readyStock;

}