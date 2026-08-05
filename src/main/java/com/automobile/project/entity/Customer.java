package com.automobile.project.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name="customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Customer name is required")
    @Column(nullable=false)
    private String name;

    @Pattern(
            regexp="^[0-9]{10}$",
            message="Phone number must contain 10 digits"
    )
    @Column(nullable=false,unique=true)
    private String phone;

    @Email(message="Invalid Email")
    @Column(nullable=false,unique=true)
    private String email;

    @NotBlank
    private String address;

}