package com.example.vendr.controllers;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.StoreRegistrationDto;
import com.example.vendr.serviceImplement.StoreServiceImp;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@AllArgsConstructor
@RestController
public class StoreAuthController {

    private final StoreServiceImp storeServiceImp;

    @PostMapping("/api/stores/register")
    @PreAuthorize("hasRole('VENDOR')")
    public ResponseEntity<Response> registerStore(@Valid @RequestBody StoreRegistrationDto storeRegistrationDto) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(storeServiceImp.registerStore(storeRegistrationDto));
        
    }
}
