package com.example.vendr.mappers;

import com.example.vendr.dtos.response.ProductResponseDto;
import com.example.vendr.dtos.response.VendorResponseDto;
import com.example.vendr.entities.UserEntity;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class VendorResponseDtoMapper implements Function<UserEntity, VendorResponseDto> {
    private final ProductDtoMapper productDtoMapper;

    public VendorResponseDtoMapper(ProductDtoMapper productDtoMapper) {
        this.productDtoMapper = productDtoMapper;
    }

    @Override
    public VendorResponseDto apply(UserEntity userEntity) {

        return VendorResponseDto.builder()
                .roles(userEntity.getRole())
                .id(userEntity.getId())
                .username(userEntity.getUsername())
                .productResponseDto(userEntity.getProductEntities()
                        .stream()
                        .map(productDtoMapper)
                        .toList()
                )
                .build();


    }
}
