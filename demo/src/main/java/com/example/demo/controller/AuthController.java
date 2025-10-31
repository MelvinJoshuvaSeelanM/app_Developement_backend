package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.model.LoginRequest;
import com.example.demo.model.JwtResponse;
import com.example.demo.repository.UserRepository;
import com.example.demo.util.JwtUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
@Tag(name = "Authentication", description = "Authentication APIs")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private JwtUtils jwtUtils;

    // ========================= SIGN IN ========================= //
    @PostMapping("/signin")
    @Operation(summary = "Sign in user")
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest) {
        try {
            // Check if user exists
            User user = userRepository.findByUsername(loginRequest.getUsername())
                    .orElse(null);
            if (user == null) {
                return ResponseEntity.badRequest().body("Error: User not found!");
            }

            System.out.println("Attempting authentication for user: " + loginRequest.getUsername());

            // Authenticate
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );

            // Set authentication context
            SecurityContextHolder.getContext().setAuthentication(authentication);

            // Generate JWT token
            String jwt = jwtUtils.generateJwtToken(loginRequest.getUsername());

            // Return response
            return ResponseEntity.ok(new JwtResponse(jwt, user.getUsername(), user.getRole()));
        } catch (Exception e) {
            System.err.println("Authentication failed: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error: Invalid username or password!");
        }
    }

    // ========================= SIGN UP ========================= //
    @PostMapping("/signup")
    @Operation(summary = "Sign up new user")
    public ResponseEntity<?> registerUser(@RequestBody User signUpRequest) {
        try {
            // Check if username or email already exists
            if (userRepository.existsByUsername(signUpRequest.getUsername())) {
                return ResponseEntity.badRequest().body("Error: Username is already taken!");
            }

            if (userRepository.existsByEmail(signUpRequest.getEmail())) {
                return ResponseEntity.badRequest().body("Error: Email is already in use!");
            }

            // Create new user object
            User user = new User();
            user.setUsername(signUpRequest.getUsername());
            user.setEmail(signUpRequest.getEmail());
            user.setPassword(encoder.encode(signUpRequest.getPassword())); // Encode password
            user.setRole(signUpRequest.getRole() != null ? signUpRequest.getRole() : "USER");
            user.setCreatedDate(LocalDateTime.now());
            user.setIsActive(true);

            // Save user to database
            userRepository.save(user);

            return ResponseEntity.ok("✅ User registered successfully!");
        } catch (Exception e) {
            System.err.println("Error registering user: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("Error: Could not register user. Please check the logs.");
        }
    }

    // ========================= GET ALL USERS (DEBUG) ========================= //
    @GetMapping("/users")
    @Operation(summary = "Get all users (debug only)")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }
}