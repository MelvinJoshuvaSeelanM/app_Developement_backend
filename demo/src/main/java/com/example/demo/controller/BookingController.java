package com.example.demo.controller;

import com.example.demo.model.Booking;
import com.example.demo.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
@Tag(name = "Booking Controller", description = "CRUD operations for Booking entity")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Operation(summary = "Create a new booking")
    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody Booking booking) {
        try {
            System.out.println("=== BOOKING CREATION START ===");
            System.out.println("Received booking: " + booking);
            
            // Only set required fields if they are null
            if (booking.getCustomerId() == null) {
                booking.setCustomerId(1L);
            }
            if (booking.getFacilityId() == null) {
                booking.setFacilityId(1L);
            }
            // Keep received data - don't override with defaults
            System.out.println("Received booking data:");
            System.out.println("- Date: " + booking.getBookingDate());
            System.out.println("- Start Time: " + booking.getStartTime());
            System.out.println("- End Time: " + booking.getEndTime());
            System.out.println("- Amount: " + booking.getTotalAmount());
            System.out.println("- Sport Type: " + booking.getSportType());
            System.out.println("- Status: " + booking.getStatus());
            
            System.out.println("Final booking before save: " + booking);
            Booking savedBooking = bookingService.createBooking(booking);
            System.out.println("✅ SUCCESS: Saved booking with ID: " + savedBooking.getId());
            System.out.println("=== BOOKING CREATION END ===");
            
            return ResponseEntity.ok(savedBooking);
        } catch (Exception e) {
            System.err.println("❌ ERROR creating booking: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(500).build();
        }
    }

    @Operation(summary = "Get all bookings")
    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @Operation(summary = "Get booking by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable Long id) {
        return bookingService.getBookingById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Update booking by ID")
    @PutMapping("/{id}")
    public ResponseEntity<Booking> updateBooking(@PathVariable Long id, @RequestBody Booking booking) {
        return ResponseEntity.ok(bookingService.updateBooking(id, booking));
    }

    @Operation(summary = "Delete booking by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Get booking statistics for admin")
    @GetMapping("/admin/stats")
    public ResponseEntity<Map<String, Object>> getBookingStats() {
        List<Booking> bookings = bookingService.getAllBookings();
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalBookings", bookings.size());
        stats.put("totalRevenue", bookings.stream().mapToDouble(b -> 
            b.getTotalAmount() != null ? b.getTotalAmount().doubleValue() : 0.0).sum());
        return ResponseEntity.ok(stats);
    }

    @Operation(summary = "Get all bookings for admin")
    @GetMapping("/admin/all")
    public ResponseEntity<List<Booking>> getAllBookingsForAdmin() {
        List<Booking> bookings = bookingService.getAllBookings();
        System.out.println("Admin requested all bookings, found: " + bookings.size());
        return ResponseEntity.ok(bookings);
    }

    @Operation(summary = "Test database connection")
    @GetMapping("/test")
    public ResponseEntity<String> testDatabase() {
        try {
            List<Booking> bookings = bookingService.getAllBookings();
            return ResponseEntity.ok("Database connected! Found " + bookings.size() + " bookings.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Database error: " + e.getMessage());
        }
    }

    @Operation(summary = "Create booking without auth (for testing)")
    @PostMapping("/simple")
    public ResponseEntity<Booking> createSimpleBooking(@RequestBody Booking booking) {
        try {
            System.out.println("🚀 Simple booking creation started");
            System.out.println("Received: " + booking);
            
            // Only set required IDs if null
            if (booking.getCustomerId() == null) booking.setCustomerId(1L);
            if (booking.getFacilityId() == null) booking.setFacilityId(1L);
            
            System.out.println("Simple booking received:");
            System.out.println("- Sport Type: " + booking.getSportType());
            System.out.println("- Date: " + booking.getBookingDate());
            System.out.println("- Start Time: " + booking.getStartTime());
            System.out.println("- End Time: " + booking.getEndTime());
            System.out.println("- Amount: " + booking.getTotalAmount());
            System.out.println("- Status: " + booking.getStatus());
            
            Booking saved = bookingService.createBooking(booking);
            System.out.println("✅ Simple booking saved with ID: " + saved.getId());
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            System.err.println("❌ Simple booking error: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(500).build();
        }
    }
}
