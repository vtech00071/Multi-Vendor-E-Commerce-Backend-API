package com.example.multi_vendor_ecommerce_api.dtos;

import com.example.multi_vendor_ecommerce_api.enums.Roles;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Service;


public record AccountCreationDto(
        String username,
        @Email(message = "please use a valid email")
        @NotNull(message = "email cannot be null")
        String email,
        String password,
        Roles  role

) {
}
