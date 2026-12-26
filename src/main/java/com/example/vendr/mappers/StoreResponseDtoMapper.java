package com.example.vendr.mappers;

import com.example.vendr.dtos.response.StoreResponseDto;
import com.example.vendr.dtos.response.UsersResponse;
import com.example.vendr.entities.UserEntity;
import com.example.vendr.entities.StoreEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@AllArgsConstructor
@Component
public class StoreResponseDtoMapper implements Function<StoreEntity, StoreResponseDto> {


    @Override
    public StoreResponseDto apply(StoreEntity vendorStoreEntity) {

        UserEntity vendor = vendorStoreEntity.getUserEntity();
        return StoreResponseDto.builder()
                .description(vendorStoreEntity.getDescription())
                .name(vendorStoreEntity.getName())
                .vendor(UsersResponse
                        .builder()
                        .createdAt(vendor.getCreateAt())
                        .id(vendor.getId())
                        .username(vendor.getUsername())
                        .email(vendor.getEmail())
                        .roles(vendor.getRole())
                        .build())
                .build();
    }
}
