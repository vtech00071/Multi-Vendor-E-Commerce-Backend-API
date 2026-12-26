package com.example.vendr.controllers;

import com.example.vendr.dtos.request.CartItemCreationDto;
import com.example.vendr.services.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/carts")
public class CartController {

    private final CartService cartService;

    @PostMapping("/addCartItem")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<?> addCart(@Valid @RequestBody CartItemCreationDto itemCreationDto, @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity
                .ok(cartService.createCart(itemCreationDto,userDetails));
    }

}
