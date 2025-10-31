package com.example.demo.controller;

import com.example.demo.model.Booking;
import com.example.demo.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@RestController
@RequestMapping("/api/test")
@CrossOrigin(origins = "*")
public class TestController {

    @Autowired
    private BookingService bookingService;

    @GetMapping("/db")
    public ResponseEntity<String> testDatabase() {
        try {
            // Create a simple test booking
            Booking testBooking = new Booking();
            testBooking.setCustomerId(1L);
            testBooking.setFacilityId(1L);
            testBooking.setBookingDate(LocalDate.now());
            testBooking.setStartTime(LocalTime.of(10, 0));
            testBooking.setEndTime(LocalTime.of(11, 0));
            testBooking.setTotalAmount(BigDecimal.valueOf(100));
            testBooking.setStatus("CONFIRMED");
            testBooking.setSportType("Test");
            
            System.out.println("Creating test booking: " + testBooking);
            Booking saved = bookingService.createBooking(testBooking);
            System.out.println("Test booking saved with ID: " + saved.getId());
            
            return ResponseEntity.ok("✅ Database working! Test booking created with ID: " + saved.getId());
        } catch (Exception e) {
            System.err.println("❌ Database error: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(500).body("❌ Database error: " + e.getMessage());
        }
    }
    
    @GetMapping("/count")
    public ResponseEntity<String> getBookingCount() {
        try {
            int count = bookingService.getAllBookings().size();
            return ResponseEntity.ok("Total bookings in database: " + count);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }
}