package com.example.vendr.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record  StoreRegistrationDto(
        @NotBlank(message = " store name cannot be null")  String name,
        @NotBlank(message = "store description cannot be null") String description,
        @NotNull(message = "vendor id  cannot be null")  Long vendorId

) {
}
