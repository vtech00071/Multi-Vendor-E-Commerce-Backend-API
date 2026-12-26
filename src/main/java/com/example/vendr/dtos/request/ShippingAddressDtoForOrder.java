package com.example.vendr.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ShippingAddressDtoForOrder(

        @NotBlank(message = "recipient name cannot be blank")
        @Size(max = 150, message = "recipient name must not exceed 150 characters")
        String recipientName,

        @NotBlank(message = "street cannot be blank")
        @Size(max = 255, message = "street must not exceed 255 characters")
        String street,

        @NotBlank(message = "city cannot be blank")
        @Size(max = 100, message = "city must not exceed 100 characters")
        String city,

        @NotBlank(message = "state cannot be blank")
        @Size(max = 100, message = "state must not exceed 100 characters")
        String state,

        @Size(max = 30, message = "postal code must not exceed 30 characters")
        String postalCode,

        @NotBlank(message = "country cannot be blank")
        @Size(max = 100, message = "country must not exceed 100 characters")
        String country,

        @NotBlank(message = "phone cannot be blank")
        @Size(max = 30, message = "phone must not exceed 30 characters")
        String phone
) {

}
