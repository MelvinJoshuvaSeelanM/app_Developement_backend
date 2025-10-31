package com.example.demo.model;

import javax.persistence.*;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Entity
@Table(name = "facilities")
@Data
@Schema(description = "Facility entity")
public class Facility {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Facility ID", example = "1")
    private Long id;
    
    @Column(nullable = false)
    @Schema(description = "Facility name", example = "Football Ground A")
    private String name;
    
    @Schema(description = "Location", example = "North Campus")
    private String location;
    
    @Schema(description = "Sport type", example = "Football")
    private String sportType;
    
    @Schema(description = "Capacity", example = "22")
    private Integer capacity;
    
    @Schema(description = "Hourly rate", example = "25.00")
    private BigDecimal hourlyRate;
    
    @Schema(description = "Status", example = "AVAILABLE")
    private String status;
}