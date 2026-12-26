package com.example.vendr.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.jspecify.annotations.NonNull;

public record ProductCreationDto(
        @Size(max = 500, message = "Your product name must not exceed 500 words.")
        @NotBlank(message = "product cannot be null") String productName,
        @Size(max = 500, message = "Your description must not exceed 500 words.")
        @NotBlank(message = "description cannot be null") String description,
        @NotNull(message = "price cannot be null") Double price,
        @NotNull(message = "stock Quantity cannot be null") Integer stockQuantity,
        @NotNull(message = "category_id cannot be null") Long category_id,
        @NotNull(message = "vendorStore_id cannot be null") Long storeId
) {
}
