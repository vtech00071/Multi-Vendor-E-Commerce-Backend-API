package com.example.vendr.dtos.response;

import com.example.vendr.enums.Roles;
import lombok.Builder;

import java.time.LocalDateTime;
@Builder
public record UsersResponse(
        Long id,
        String username,
        String email,
        LocalDateTime createdAt,
        Roles roles


) {
}
