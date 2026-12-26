package com.example.vendr.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record CategoryCreationDto(
        @Size(max = 500, message = "Your category name must not exceed 500 words.")
        @NotBlank(message = " store name cannot be null") String categoryName,
        @Size(max = 500, message = "Your description must not exceed 500 words.")
        @NotBlank(message = "store description cannot be null") String description
) {
}
