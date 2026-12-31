package com.example.vendr.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VendorController {

    @GetMapping("/api/v1/vendors/nearby")
    public ResponseEntity<?> getNearbyVendors(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok("hello");
    }
}
