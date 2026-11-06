package com.example.multi_vendor_ecommerce_api.controllers;

import com.example.multi_vendor_ecommerce_api.Response.Response;
import com.example.multi_vendor_ecommerce_api.dtos.StoreRegistrationDto;
import com.example.multi_vendor_ecommerce_api.dtos.StoreResponseDto;
import com.example.multi_vendor_ecommerce_api.services.StoreService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Key;
import java.util.List;
import java.util.Map;

@AllArgsConstructor
@RestController
public class StoreController {

    //the reason why it didnt work was because there is not all argconstructor which is very important
    private final StoreService storeService;


    //this place i am going to return it with dto
    @GetMapping("/api/stores")
    public ResponseEntity<List<StoreResponseDto>> getAllStores() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(storeService.getAllStores());
    }

    //here i am going to try the json managed reference

    @GetMapping("/api/stores/{id}")
    public ResponseEntity<StoreResponseDto> getStoreById(@PathVariable Long id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(storeService.getStoreById(id));
    }

    //this is the endpoint to edit the name
    @PatchMapping("/api/stores/name/{id}")
    public ResponseEntity<Response> updateName(@PathVariable Long id, @RequestBody StoreRegistrationDto newName) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(storeService.updateStoreName(id,newName));
    }

    //this is the endpoint to update the description

    //this is the endpoint to edit the name
    @PatchMapping("/api/stores/decription/{id}")
    public ResponseEntity<Response> updateDescription(@PathVariable Long id, @RequestBody StoreRegistrationDto newDescription) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(storeService.updateStoreDescription(id,newDescription));
    }

    @PatchMapping("/api/stores/updateStore/{id}")
    public ResponseEntity<Response> updateStore(@PathVariable Long id, @RequestBody Map<String ,Object > updatedStoreInfo) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(storeService.updateStore(id,updatedStoreInfo));
    }

    @DeleteMapping("/api/stores/{id}")
    public ResponseEntity<Response> deleteStore(@PathVariable Long id){
        return  ResponseEntity
                .status(HttpStatus.OK)
                .body(storeService.deleteStore(id));
    }

}
