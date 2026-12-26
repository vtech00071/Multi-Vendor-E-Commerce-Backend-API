package com.example.vendr.mappers;

import com.example.vendr.dtos.response.ProductReviewResponseDto;
import com.example.vendr.dtos.response.UsersResponse;
import com.example.vendr.entities.ProductEntity;
import com.example.vendr.entities.ProductReviewEntity;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class ProductReviewResponseDtoMapper implements Function<ProductReviewEntity, ProductReviewResponseDto> {

    @Override
    public ProductReviewResponseDto apply(ProductReviewEntity productReviewEntity) {
        return ProductReviewResponseDto.builder().comment(productReviewEntity.getComment())
                .rating(productReviewEntity.getRating())
                .timeStamps(productReviewEntity.getCreateAt())
                .userEntity(UsersResponse.builder()
                        .roles(productReviewEntity.getUserEntity().getRole())
                        .username(productReviewEntity.getUserEntity().getUsername())
                        .email(productReviewEntity.getUserEntity().getUsername())
                        .build()
                )
                .build();
    }
}
