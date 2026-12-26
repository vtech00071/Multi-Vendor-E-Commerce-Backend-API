package com.example.vendr.controllers;

import com.example.vendr.dtos.request.ProductCreationDto;
import com.example.vendr.services.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    @PostMapping("/createProduct")
    //i will make sure that is only vendor that can create a product but for now let anyone create it for testing sake
//    @PreAuthorize("hasRole('VENDOR')")
    public ResponseEntity<?> createProduct(@Valid @RequestBody ProductCreationDto productCreationDto) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(productService.createProduct(productCreationDto));
    }

    @GetMapping("/getProductByCategory")
    public ResponseEntity<?> getProductByCategory(@RequestParam String category) {
        return ResponseEntity.ok(productService.getPhonesCategory(category));
    }

    @GetMapping("/getProductsByPrice")
    public ResponseEntity<?> getProductsByPrice(@RequestParam double  minPrice , double maxPrice) {
        return ResponseEntity.ok(productService.getProductsByPrice(minPrice,maxPrice));
    }

    @GetMapping("/getProductsByStore")
    public ResponseEntity<?> getProductsByStore(@RequestParam Long storeId) {
        return ResponseEntity.ok(productService.getProductsByStore(storeId));
    }

    @GetMapping("/sortProduct")
    //this direction can either be ascending or descending
    public ResponseEntity<?> sortProduct(@RequestParam String  sortBy,String direction ) {
        return ResponseEntity.ok(productService.sortProduct(sortBy,direction));
    }


    @GetMapping("/getAllProducts")
    public ResponseEntity<?> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }
}
