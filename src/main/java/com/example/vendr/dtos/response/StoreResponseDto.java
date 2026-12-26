package com.example.vendr.dtos.response;

import lombok.Builder;

@Builder
public record  StoreResponseDto(
        String name ,
        String description,
        UsersResponse vendor

) {
}
