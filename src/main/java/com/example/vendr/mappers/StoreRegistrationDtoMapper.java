package com.example.vendr.mappers;

import com.example.vendr.dtos.request.StoreRegistrationDto;
import com.example.vendr.entities.StoreEntity;
import org.springframework.stereotype.Component;

import java.util.function.Function;
@Component
public class StoreRegistrationDtoMapper implements Function<StoreRegistrationDto, StoreEntity> {
    @Override
    public StoreEntity apply(StoreRegistrationDto storeRegistrationDto) {
        return StoreEntity
                .builder()
                .name(storeRegistrationDto.name())
                .description(storeRegistrationDto.description())
                .build();
    }
}
