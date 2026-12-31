package com.example.vendr.controllers;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.StoreRegistrationDto;
import com.example.vendr.dtos.response.StoreResponseDto;
import com.example.vendr.services.ProductService;
import com.example.vendr.services.StoreService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@AllArgsConstructor
@RestController
public class StoreController {

    private final StoreService storeService;
    private final ProductService productService;


    //this place i am going to return it with dto
    @GetMapping("/api/v1/stores")
    public ResponseEntity<List<StoreResponseDto>> getAllStores() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(storeService.getAllStores());
    }

    //here i am going to try the json managed reference

    @GetMapping("/api/v1/stores/{id}")
    public ResponseEntity<StoreResponseDto> getStoreById(@PathVariable Long id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(storeService.getStoreById(id));
    }

    @GetMapping("/api/v1/stores/{storeId}/products")
    public ResponseEntity<?> getProductsByStore(@PathVariable Long storeId) {
        return ResponseEntity.ok(productService.getProductsByStore(storeId));
    }

    //this is the endpoint to edit the name
    @PatchMapping("/api/v1/stores/{id}/name")
    public ResponseEntity<Response> updateName(@PathVariable Long id, @RequestBody StoreRegistrationDto newName) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(storeService.updateStoreName(id,newName));
    }

    //this is the endpoint to update the description

    //this is the endpoint to edit the name
    @PatchMapping("/api/v1/stores/{id}/description")
    public ResponseEntity<Response> updateDescription(@PathVariable Long id, @RequestBody StoreRegistrationDto newDescription) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(storeService.updateStoreDescription(id,newDescription));
    }

    @PatchMapping("/api/v1/stores/{id}")
    public ResponseEntity<Response> updateStore(@PathVariable Long id, @RequestBody Map<String ,Object > updatedStoreInfo) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(storeService.updateStore(id,updatedStoreInfo));
    }

    @DeleteMapping("/api/v1/stores/{id}")
    public ResponseEntity<Response> deleteStore(@PathVariable Long id){
        return  ResponseEntity
                .status(HttpStatus.OK)
                .body(storeService.deleteStore(id));
    }

}
