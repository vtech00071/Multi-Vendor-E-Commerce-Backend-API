package com.example.vendr.controllers;

import com.example.vendr.dtos.request.ProductCreationDto;
import com.example.vendr.services.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @PreAuthorize("hasRole('VENDOR')")
    public ResponseEntity<?> createProduct(@Valid @RequestBody ProductCreationDto productCreationDto, @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(productService.createProduct(productCreationDto,userDetails));
    }

    @GetMapping("/category")
    public ResponseEntity<?> getProductByCategory(@RequestParam String category) {
        return ResponseEntity.ok(productService.getPhonesCategory(category));
    }

    @GetMapping("/price-range")
    public ResponseEntity<?> getProductsByPrice(@RequestParam double minPrice, @RequestParam double maxPrice) {
        return ResponseEntity.ok(productService.getProductsByPrice(minPrice,maxPrice));
    }

    @GetMapping("/sort")
    //this direction can either be ascending or descending
    public ResponseEntity<?> sortProduct(@RequestParam String sortBy, @RequestParam String direction) {
        return ResponseEntity.ok(productService.sortProduct(sortBy,direction));
    }


    @GetMapping
    public ResponseEntity<?> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }
}
