package com.example.vendr.dtos.request;

import jakarta.validation.constraints.NotBlank;

public record LoginRequestDto(
        @NotBlank(message = "username cannot be blank") String username,
        @NotBlank(message = "password cannot be blank") String password
) {

}
