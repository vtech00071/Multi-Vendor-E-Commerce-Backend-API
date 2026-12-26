package com.example.vendr.dtos.request;

import jakarta.validation.constraints.Pattern;

public record  ForgetPasswordVerifyDto (
        String email,
        @Pattern(regexp = "^(?=.*[A-Z])(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$", message = "Password must be at least 8 characters long, contain one uppercase letter, and one special character")
        String newPassword,
        String  otp

){
}
