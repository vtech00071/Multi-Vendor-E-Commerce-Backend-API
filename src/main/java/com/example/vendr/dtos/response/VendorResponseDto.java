package com.example.vendr.dtos.response;

import com.example.vendr.entities.CategoryEntity;
import com.example.vendr.enums.Roles;
import com.example.vendr.services.CategoryService;
import lombok.Builder;


import java.time.LocalDateTime;
import java.util.List;

@Builder
public record VendorResponseDto(
        Long id,
        String username,
        Roles roles,
        List<ProductResponseDto> productResponseDto

) {
}
