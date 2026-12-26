package com.example.vendr.serviceImplement;

import com.example.vendr.Response.Response;

import com.example.vendr.dtos.response.StoreResponseDto;
import com.example.vendr.entities.StoreEntity;
import com.example.vendr.entities.UserEntity;
import com.example.vendr.enums.Roles;
import com.example.vendr.exceptions.BlankFieldException;
import com.example.vendr.exceptions.ForbiddenException;
import com.example.vendr.exceptions.StoreDoesNotExist;
import com.example.vendr.exceptions.InvalidCredentialsRuntimeException;
import com.example.vendr.mappers.StoreRegistrationDtoMapper;
import com.example.vendr.mappers.StoreResponseDtoMapper;
import com.example.vendr.mappers.UserDtoMapper;
import com.example.vendr.repositories.StoreRepository;
import com.example.vendr.repositories.UserRepository;
import com.example.vendr.services.StoreService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import com.example.vendr.dtos.request.StoreRegistrationDto;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;
import org.springframework.validation.annotation.Validated;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Builder
@Data
@Validated
@AllArgsConstructor
@Service
public class StoreServiceImp implements StoreService {

    private final StoreRepository storeRepository;
    private final UserRepository userRepository;
    private final StoreRegistrationDtoMapper storeRegistrationDtoMapper;
    private final StoreEntity vendorStoreEntity;
    private final StoreResponseDtoMapper storeResponseDtoMapper;
    private final UserDtoMapper userDtoMapper;

    @Override
    public Response registerStore(@Valid StoreRegistrationDto storeRegistrationDto) {

        UserEntity userEntity = userRepository.findById(storeRegistrationDto.vendorId())
                .orElseThrow(() -> new InvalidCredentialsRuntimeException("this user does not exist please try again"));

        if (!userEntity.getRole().equals(Roles.VENDOR)) {
            throw new ForbiddenException("this user is not a vendor please try again");
        }
        vendorStoreEntity.setUserEntity(userEntity);
        vendorStoreEntity.setName(storeRegistrationDto.name());
        vendorStoreEntity.setDescription(storeRegistrationDto.description());
        storeRepository.save(vendorStoreEntity);
        return Response
                .builder()
                .message("store created successfully")
                .statusCode(HttpStatus.OK)
                .timeStamp(LocalDateTime.now())
                .build();

    }

    @Override
    public List<StoreResponseDto> getAllStores() {

        return storeRepository
                .findByDeletedFalse()
                .stream()
                .map(storeResponseDtoMapper).toList();
    }

    //this is to get the store by id
    @Override
    public StoreResponseDto getStoreById(Long id) {

        StoreEntity vendorStoreEntity = storeRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new StoreDoesNotExist("store does not exist please try again"));

        return storeResponseDtoMapper.apply(vendorStoreEntity);

    }

    @Override
    //starting from here we want to update the store information
    public Response updateStoreName(Long id, StoreRegistrationDto newName) {
        String updatedName = newName.name();
        //here i want to check if the field is blank
        if (updatedName == null || updatedName.isBlank()) {
            throw new BlankFieldException("blank field please try again");
        }
        StoreEntity updatedStoreEntity = storeRepository.findById(id)
                .orElseThrow(() -> new StoreDoesNotExist("store does not exist please try again"));

        vendorStoreEntity.setName(newName.name());
        storeRepository.save(updatedStoreEntity);

        return Response
                .builder()
                .timeStamp(LocalDateTime.now())
                .message("store name updated successfully")
                .statusCode(HttpStatus.OK).build();


    }

    @Override
    public Response updateStoreDescription(Long id, StoreRegistrationDto newDescription) {
        String updatedDescription = newDescription.description();
        //here i want to check if the field is blank
        if (updatedDescription == null || updatedDescription.isBlank()) {
            throw new BlankFieldException("blank field please try again");
        }
        StoreEntity updatedStoreEntity = storeRepository.findById(id)
                .orElseThrow(() -> new StoreDoesNotExist("store does not exist please try again"));

        vendorStoreEntity.setName(updatedDescription);
        storeRepository.save(updatedStoreEntity);

        return Response
                .builder()
                .timeStamp(LocalDateTime.now())
                .message("store description updated successfully")
                .statusCode(HttpStatus.OK).build();

    }

    @Override
    //this is the general form of assignment but it can cause over posting and mass asignment thats why we dont use the dynamic sort
    public Response updateStore(Long id, Map<String, Object> updatedStoreInfo) {
        //check if the store that you want to update or modify  exist
        StoreEntity existingStoreEntity = storeRepository.findById(id)
                .orElseThrow(() -> new StoreDoesNotExist("this store does not exist please try again"));

        if (updatedStoreInfo.values().stream().anyMatch(Objects::isNull)) {
            throw new BlankFieldException("blank field please try again");
        }
        updatedStoreInfo.forEach((key, value) -> {
            Field field = ReflectionUtils.findField(StoreEntity.class, key);
            if (field != null) {

                //here we are going to change it from private to non private
                field.setAccessible(true);
                ReflectionUtils.setField(field, existingStoreEntity, value);

            }
        });
        //with this place the editing is permanent
        storeRepository.save(existingStoreEntity);

        return Response.builder()
                .statusCode(HttpStatus.OK)
                .timeStamp(LocalDateTime.now())
                .message("store have been updated successfully")
                .build();
    }

    @Override
    //this is where i implemented soft delete
    public Response deleteStore(Long id) {

        StoreEntity storeEntity = storeRepository.findById(id)
                .orElseThrow(() -> new StoreDoesNotExist("this store does not exist please try again"));

        storeEntity.setDeleted(true);
        storeRepository.save(storeEntity);

        return Response.builder()
                .message("store have been deleted successfully after 30 days it will be totally gone")
                .timeStamp(LocalDateTime.now())
                .statusCode(HttpStatus.OK)
                .build();


    }
}
