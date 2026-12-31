package com.example.vendr.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProductReviewCreationDto(

        @Size(max = 500, message = "Your description must not exceed 500 words.")
        @NotBlank(message = "description cannot be null") String comment,
       //will this work 
       @Size(max = 5 , min = 1 , message = "rating can not be less than 0 or greater than 5 ")
       @NotNull(message = "price cannot be null") int rating,
        @NotNull(message = "category_id cannot be null") Long product_id,
        @NotNull(message = "category_id cannot be null") Long user_id
) {
}
