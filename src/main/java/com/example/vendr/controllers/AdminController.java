package com.example.vendr.controllers;

import com.example.vendr.dtos.response.UsersResponse;
import com.example.vendr.services.AdminService;
import com.example.vendr.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {


    private final AdminService adminService;
    private final UserService userService;


    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }


    @GetMapping("/orders")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getOrders() {
        return ResponseEntity.ok(adminService.getAllOrders());
    }


    @PatchMapping("products/{id}/disable ")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> disableAProduct(@PathVariable Long  id) {
        return ResponseEntity.ok(adminService.disableAProduct(id));
    }

    @PatchMapping("users/{id}/disable ")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> disableAUser(@PathVariable Long  id) {
        return ResponseEntity.ok(adminService.disableAProduct(id));
    }


}
