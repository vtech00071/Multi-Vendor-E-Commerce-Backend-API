package com.example.vendr.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CartItemCreationDto(
        @NotNull(message = " product id  cannot be null") Long product_id,
        @NotNull(message = " quantity  cannot be null")int quantity
) {
}
