package com.parking.management.controller;

import com.parking.management.dto.AddParkingSlotRequestDto;
import com.parking.management.dto.RevenueResponseDto;
import com.parking.management.dto.AuthRequestDto;
import com.parking.management.entity.Role;
import com.parking.management.entity.User;
import com.parking.management.repository.UserRepository;
import com.parking.management.service.AdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Add parking slot
    @PostMapping("/add-slot")
    @ResponseStatus(HttpStatus.CREATED)
    public String addSlot(@Valid @RequestBody AddParkingSlotRequestDto request) {
        adminService.addParkingSlot(request);
        return "Parking slot added successfully";
    }

    // Get today's revenue
    @GetMapping("/revenue")
    public RevenueResponseDto getTodayRevenue() {
        return adminService.getTodayRevenue();
    }

    // ✅ Create a new admin safely
    @PostMapping("/create-admin")
    @PreAuthorize("hasRole('ADMIN')") // Only admins can create admins
    @ResponseStatus(HttpStatus.CREATED)
    public String createAdmin(@Valid @RequestBody AuthRequestDto request) {

        // Check if username already exists
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return "Username already exists";
        }

        // Create new admin
        User admin = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.ADMIN)
                .build();

        userRepository.save(admin);
        return "Admin created successfully";
    }
}
