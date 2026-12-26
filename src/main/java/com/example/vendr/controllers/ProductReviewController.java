package com.example.vendr.controllers;

import com.example.vendr.dtos.request.ProductReviewRequestDto;
import com.example.vendr.services.ProductReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/productReviews")
@RequiredArgsConstructor
public class ProductReviewController {

    private final ProductReviewService productReviewService;


    @PostMapping("/createProductReviews")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<?> createProduct(@RequestBody ProductReviewRequestDto productReviewRequestDto, @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity
                .ok(productReviewService.createReview(productReviewRequestDto,userDetails));
    }

    @GetMapping("/getAllProductsReview")
    public ResponseEntity<?> getAllProductsReview() {
        return ResponseEntity
                .ok(productReviewService.getAllReviews());
    }
}
