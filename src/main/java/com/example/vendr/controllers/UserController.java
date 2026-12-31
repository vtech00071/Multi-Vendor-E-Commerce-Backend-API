package com.example.vendr.controllers;

import com.example.vendr.dtos.request.AccountRegistrationDto;
import com.example.vendr.dtos.request.RangeRequestDto;
import com.example.vendr.dtos.request.UserLocationRequestDto;
import com.example.vendr.dtos.request.PasswordUpdateDto;
import com.example.vendr.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;


    //user controller should not be able to get all users
//    @GetMapping
//    public ResponseEntity<?> getUsers() {
//        return ResponseEntity.ok(userService.getAllUsers());
//    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PatchMapping("/email/{id}")
    public ResponseEntity<?> updateEmail(@PathVariable Long id, @RequestBody @Valid AccountRegistrationDto newEmail) {
        return ResponseEntity.ok(userService.updateEmail(id, newEmail));
    }


    @PatchMapping("/password/{id}")
    public ResponseEntity<?> updatePassword(@PathVariable Long id, @RequestBody PasswordUpdateDto newPassword) {
        return ResponseEntity.ok(userService.updatePassword(id, newPassword));
    }


    @PatchMapping("/username/{id}")
    public ResponseEntity<?> updateUsername(@PathVariable Long id, @RequestBody AccountRegistrationDto newUsername) {
        return ResponseEntity.ok(userService.updateUsername(id, newUsername));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updateProfile(@PathVariable Long id, @RequestBody Map<String, Object> newUserUpdate) {
        return ResponseEntity.ok(userService.updateProfile(id, newUserUpdate));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.deleteUser(id));
    }


    @PostMapping("/location")
    public ResponseEntity<?> saveUserLocation(@Valid @RequestBody UserLocationRequestDto locationRequestDto, @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity
                .ok(userService.saveUserLocation(locationRequestDto, userDetails));
    }

    @PatchMapping("/updateLocation")
    public ResponseEntity<?> updateUserLocation(@Valid @RequestBody UserLocationRequestDto locationRequestDto, @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity
                .ok(userService.updateUserLocation(locationRequestDto, userDetails));
    }


        @PostMapping("/nearby")
    public ResponseEntity<?> getNearbyVendors(@AuthenticationPrincipal UserDetails userDetails,@RequestBody RangeRequestDto rangeRequestDto) {
        return ResponseEntity.ok(userService.getNearbyVendor(userDetails,rangeRequestDto));
    }


}
