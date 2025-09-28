package com.example.Real_Estate.controller;

import com.example.Real_Estate.dto.AuthResponse;
import com.example.Real_Estate.dto.LoginDto;
import com.example.Real_Estate.dto.RegisterDto;
import com.example.Real_Estate.model.Property;
import com.example.Real_Estate.model.Role;
import com.example.Real_Estate.model.User;
import com.example.Real_Estate.repository.RoleRepository;
import com.example.Real_Estate.security.JwtUtil;
import com.example.Real_Estate.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@CrossOrigin(origins = "http://localhost:5173") // Or wherever your React app run
@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthenticationManager authManager;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private UserService userService;
    @Autowired private RoleRepository roleRepo;
    @Autowired private PasswordEncoder encoder;



    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterDto dto) {
        try {
            // Check existing user
            if (userService.findByUsername(dto.getUsername()).isPresent()) {
                return ResponseEntity.badRequest().body("Username already taken.");
            }

            // Lookup role
            Role role = roleRepo.findByName(dto.getRole().toUpperCase())
                    .orElseThrow(() -> new RuntimeException("Role not found: " + dto.getRole()));

            // Create user
            User user = new User();
            user.setUsername(dto.getUsername());
            user.setPassword(encoder.encode(dto.getPassword()));
            user.setRoles(Set.of(role));
            userService.save(user);

            return ResponseEntity.ok("User registered!");
        } catch (Exception e) {
            // Log the exception to console or logger
            e.printStackTrace();
            return ResponseEntity.status(500).body("Registration failed: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDto dto) {
        try {
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword()));
            UserDetails user = userService.loadUserByUsername(dto.getUsername());
            String token = jwtUtil.generateToken(user);
            return ResponseEntity.ok(new AuthResponse(token));
        } catch (Exception ex) {
            ex.printStackTrace(); // Print full stack trace
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Login failed: " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }
    }




}

