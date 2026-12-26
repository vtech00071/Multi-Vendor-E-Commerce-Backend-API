package com.example.vendr.dtos.response;

import com.example.vendr.entities.UserEntity;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ProductReviewResponseDto(
        int  rating, String comment, LocalDateTime timeStamps, UsersResponse userEntity

) {
}
