package com.example.vendr.controllers;

import com.example.vendr.dtos.request.ShippingAddressDtoForOrder;
import com.example.vendr.serviceImplement.OrderServiceImp;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderServiceImp orderServiceImp;


    @PostMapping("/createOrder")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<?> createOrder(@Valid @RequestBody ShippingAddressDtoForOrder shippingAddressDtoForOrder, @AuthenticationPrincipal UserDetails userDetails) {
       return  ResponseEntity.ok(orderServiceImp.checkout(shippingAddressDtoForOrder, userDetails));

    }


    @PostMapping("/cancel")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<?> cancelOrder( @AuthenticationPrincipal UserDetails userDetails) {
        return  ResponseEntity.ok(orderServiceImp.cancelOrder(userDetails));

    }

}
