package com.example.vendr.dtos.request;

public record EditOtpEmailDto(
        String previousEmail,
        String newEmail
)
{
}
