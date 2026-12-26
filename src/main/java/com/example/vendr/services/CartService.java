package com.example.vendr.services;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.CartItemCreationDto;
import jakarta.validation.Valid;
import org.springframework.security.core.userdetails.UserDetails;


public interface CartService {

    // i will have to seperate this method this one is doing too much
    Response createCart(@Valid  CartItemCreationDto itemCreationDto, UserDetails userDetails);
}
