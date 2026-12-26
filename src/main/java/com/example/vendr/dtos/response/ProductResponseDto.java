package com.example.vendr.dtos.response;

import com.example.vendr.dtos.request.CategoryCreationDto;
import com.example.vendr.entities.ProductReviewEntity;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;

@Builder
public record ProductResponseDto(
        Long product_id ,
        String productName,
        String productDescription,
        BigDecimal price,
        int stockQuantity,
        CategoryCreationDto category,
        StoreResponseDto storeEntity,
       List<ProductReviewResponseDto> productReviewResponseDtos

) {
}
