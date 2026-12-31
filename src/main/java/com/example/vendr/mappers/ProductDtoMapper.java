package com.example.vendr.mappers;

import com.example.vendr.dtos.request.CategoryCreationDto;
import com.example.vendr.dtos.response.ProductResponseDto;
import com.example.vendr.dtos.response.StoreResponseDto;
import com.example.vendr.dtos.response.UsersResponse;
import com.example.vendr.entities.ProductEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
@RequiredArgsConstructor
public class ProductDtoMapper implements Function<ProductEntity, ProductResponseDto> {

    private final ProductReviewResponseDtoMapper productReviewResponseDtoMapper;

    @Override
    public ProductResponseDto apply(ProductEntity productEntity) {


        return ProductResponseDto.builder()
                .product_id(productEntity.getId())
                .productName(productEntity.getProductName())
                .productDescription(productEntity.getDescription())
                .price(productEntity.getPrice())
                .stockQuantity(productEntity.getStockQuantity())
                //this is the product review entities
                .productReviewResponseDtos(
                        productEntity.getProductReviewEntities()
                                .stream()
                                .map(productReviewResponseDtoMapper)
                                .toList()

                )
                .category(
                        CategoryCreationDto.builder()
                                .categoryName(productEntity.getCategory().getCategoryName())
                                .description(productEntity.getCategory().getCategoryDescription())
                                .build()
                )
                .storeEntity(
                        StoreResponseDto.builder()
                                .name(productEntity.getUserEntity().getVendorStoreEntity().getName())
                                .description(productEntity.getUserEntity().getVendorStoreEntity().getDescription())
                                .vendor(UsersResponse.builder()
                                        .id(productEntity.getUserEntity().getId())
                                        .username(productEntity.getUserEntity().getUsername())
                                        .email(productEntity.getUserEntity().getEmail())
                                        .createdAt(productEntity.getUserEntity().getCreateAt())
                                        .roles(productEntity.getUserEntity().getRole())
                                        .build())
                                .build()
                )
                .build();
    }
}
