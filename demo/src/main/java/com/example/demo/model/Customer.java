package com.example.demo.model;

import javax.persistence.*;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;

@Entity
@Table(name = "customers")
@Data
@Schema(description = "Customer entity")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Customer ID", example = "1")
    private Long id;

    @Column(nullable = false)
    @Schema(description = "Customer name", example = "John Doe")
    private String name;

    @Schema(description = "Phone number", example = "+1234567890")
    private String phoneNumber;

    @Column(unique = true)
    @Schema(description = "Email address", example = "customer@example.com")
    private String email;

    @Schema(description = "Registration date")
    private LocalDate registrationDate;

    @Schema(description = "Preferred sports", example = "Football, Basketball")
    private String preferredSports;
}
