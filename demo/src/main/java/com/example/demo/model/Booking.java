package com.example.demo.model;

import javax.persistence.*;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "bookings")
@Data
@Schema(description = "Booking entity")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Booking ID", example = "1")
    private Long id;

    @Column(nullable = false)
    @Schema(description = "Customer ID", example = "1")
    private Long customerId;

    @Column(nullable = false)
    @Schema(description = "Facility ID", example = "1")
    private Long facilityId;

    @Schema(description = "Booking date", example = "2024-01-15")
    private LocalDate bookingDate;
    
    @Schema(description = "Start time", example = "10:00")
    private LocalTime startTime;
    
    @Schema(description = "End time", example = "12:00")
    private LocalTime endTime;

    @Schema(description = "Total amount", example = "50.00")
    private BigDecimal totalAmount;
    
    @Schema(description = "Booking status", example = "BOOKED")
    private String status;
    
    @Schema(description = "Sport type", example = "Football")
    private String sportType;
}
