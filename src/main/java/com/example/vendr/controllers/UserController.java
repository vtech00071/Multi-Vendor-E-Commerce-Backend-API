package com.example.vendr.controllers;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.AccountRegistrationDto;

import com.example.vendr.dtos.response.UsersResponse;
import com.example.vendr.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.example.vendr.dtos.request.PasswordUpdateDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    //what this method will do is that it will return all the users and their roles
    @GetMapping("/api/users")
    public ResponseEntity<List<UsersResponse>> getUsers() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userService.getAllUsers());
    }

    @GetMapping("/api/users/{id}")
    public ResponseEntity<UsersResponse> getUserById(@PathVariable Long id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userService.getUserById(id));
    }

    //this is the endpoint to edit the email
    //the valid will be used to validate the email
    @PatchMapping("/api/users/email/{id}")
    public ResponseEntity<Response> updateEmail(@PathVariable Long id, @RequestBody @Valid AccountRegistrationDto newEmail) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userService.updateEmail(id, newEmail));
    }


    @PatchMapping("/api/users/password/{id}")
    public ResponseEntity<Response> updatePassword(@PathVariable Long id, @RequestBody PasswordUpdateDto newPassword) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userService.updatePassword(id, newPassword));
    }


    @PatchMapping("/api/users/username/{id}")
    public ResponseEntity<Response> updateUsername(@PathVariable Long id, @RequestBody AccountRegistrationDto newUsername) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userService.updateUsername(id, newUsername));
    }

    //this is the dynamic merge
    @PatchMapping("/api/users/{id}")
    public ResponseEntity<Response> updateProfile(@PathVariable Long id, @RequestBody Map<String, Object> newUserUpdate) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userService.updateProfile(id, newUserUpdate));
    }

    @DeleteMapping("/api/users/delete/{id}")
    public ResponseEntity<Response> deleteUser(@PathVariable Long id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userService.deleteUser(id));
    }



}
