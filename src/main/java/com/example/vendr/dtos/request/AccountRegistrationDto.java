package com.example.vendr.dtos.request;

import com.example.vendr.enums.Roles;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record AccountRegistrationDto(
        @NotBlank(message = "firstname cannot be null")String firstname,
        @NotBlank(message = "lastname cannot be null")String lastname,
        @NotBlank(message = "firstname cannot be null")String username,
        @NotBlank(message = "email cannot be null")
        @Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$" , message = "invalid email please try again")
        String email,
        @NotBlank(message = "password cannot be null")
        @Pattern(regexp = "^(?=.*[A-Z])(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$", message = "Password must be at least 8 characters long, contain one uppercase letter, and one special character")
        String password,
        @NotNull(message = "role cannot be null")  Roles  role

) {
}
