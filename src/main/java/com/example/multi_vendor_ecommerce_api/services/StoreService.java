package com.example.multi_vendor_ecommerce_api.services;

import com.example.multi_vendor_ecommerce_api.Response.Response;
import com.example.multi_vendor_ecommerce_api.dtos.StoreRegistrationDto;
import com.example.multi_vendor_ecommerce_api.dtos.StoreResponseDto;
import com.example.multi_vendor_ecommerce_api.entity.User;
import com.example.multi_vendor_ecommerce_api.entity.VendorStore;
import com.example.multi_vendor_ecommerce_api.enums.Roles;
import com.example.multi_vendor_ecommerce_api.exceptions.BlankFieldException;
import com.example.multi_vendor_ecommerce_api.exceptions.ForbiddenException;
import com.example.multi_vendor_ecommerce_api.exceptions.StoreDoesNotExist;
import com.example.multi_vendor_ecommerce_api.exceptions.UserDoestNotExist;
import com.example.multi_vendor_ecommerce_api.mappers.StoreRegistrationDtoMapper;
import com.example.multi_vendor_ecommerce_api.mappers.StoreResponseDtoMapper;
import com.example.multi_vendor_ecommerce_api.mappers.UserDtoMapper;
import com.example.multi_vendor_ecommerce_api.repositories.StoreRepository;
import com.example.multi_vendor_ecommerce_api.repositories.UserRepository;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Builder
@Data

@AllArgsConstructor
@Service
public class StoreService {

    private final StoreRepository storeRepository;
    private final UserRepository userRepository;
    private final StoreRegistrationDtoMapper storeRegistrationDtoMapper;
    private final VendorStore vendorStore;
    private final StoreResponseDtoMapper storeResponseDtoMapper;
    private final UserDtoMapper userDtoMapper;

    public Response registerStore(StoreRegistrationDto storeRegistrationDto) {

        List<String> fields = new ArrayList<>();
        fields.add(storeRegistrationDto.name());
        fields.add(storeRegistrationDto.description());

        if (fields.stream().anyMatch(String::isBlank)) {
            throw new BlankFieldException("field is blank please try again later");
        }

        //we want to check if the user that want to create the store exists
        User user = userRepository.findById(storeRegistrationDto.vendorId())
                .orElseThrow(() -> new UserDoestNotExist("this user does not exist please try again"));

        //we want to check if that user that you are trying to create a store is actually a vendor because if hes not a vendor he should not be able to cvreate a store
        if (!user.getRole().equals(Roles.VENDOR)) {
            throw new ForbiddenException("this user is not a vendor please try again");
        }

        //the next thing is that we need to check that the name of the vendor is approved by the admin but that i will add
        //that later its one of the feature that i want us to make sure that we need

        vendorStore.setVendor(user);
        vendorStore.setName(storeRegistrationDto.name());
        vendorStore.setDescription(storeRegistrationDto.description());


        storeRepository.save(vendorStore);
        return Response
                .builder()
                .message("store created successfully")
                .statusCode(HttpStatus.OK.value())
                .timeStamp(LocalDateTime.now())
                .build();

    }

    public List<StoreResponseDto> getAllStores() {

        return storeRepository
                .findByDeletedFalse()
                .stream()
                .map(storeResponseDtoMapper).toList();
    }

    //this is to get the store by id

    public StoreResponseDto getStoreById(Long id) {

        VendorStore vendorStore = storeRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new StoreDoesNotExist("store does not exist please try again"));

        return storeResponseDtoMapper.apply(vendorStore);

    }

    //starting from here we want to update the store information
    public Response updateStoreName(Long id, StoreRegistrationDto newName) {
        String updatedName = newName.name();
        //here i want to check if the field is blank
        if (updatedName == null || updatedName.isBlank()) {
            throw new BlankFieldException("blank field please try again");
        }
        VendorStore updatedStore = storeRepository.findById(id)
                .orElseThrow(() -> new StoreDoesNotExist("store does not exist please try again"));

        vendorStore.setName(newName.name());
        storeRepository.save(updatedStore);

        return Response
                .builder()
                .timeStamp(LocalDateTime.now())
                .message("store name updated successfully")
                .statusCode(HttpStatus.OK.value()).build();


    }

    public Response updateStoreDescription(Long id, StoreRegistrationDto newDescription) {
        String updatedDescription = newDescription.description();
        //here i want to check if the field is blank
        if (updatedDescription == null || updatedDescription.isBlank()) {
            throw new BlankFieldException("blank field please try again");
        }
        VendorStore updatedStore = storeRepository.findById(id)
                .orElseThrow(() -> new StoreDoesNotExist("store does not exist please try again"));

        vendorStore.setName(updatedDescription);
        storeRepository.save(updatedStore);

        return Response
                .builder()
                .timeStamp(LocalDateTime.now())
                .message("store description updated successfully")
                .statusCode(HttpStatus.OK.value()).build();

    }

    //this is the general form of assignment but it can cause over posting and mass asignment thats why we dont use the dynamic sort
    public Response updateStore(Long id, Map<String, Object> updatedStoreInfo) {
        //check if the store that you want to update or modify  exist
        VendorStore existingStore = storeRepository.findById(id)
                .orElseThrow(() -> new StoreDoesNotExist("this store does not exist please try again"));

        if (updatedStoreInfo.values().stream().anyMatch(Objects::isNull)) {
            throw new BlankFieldException("blank field please try again");
        }
        updatedStoreInfo.forEach((key, value) -> {
            Field field = ReflectionUtils.findField(VendorStore.class, key);
            if (field != null) {

                //here we are going to change it from private to non private
                field.setAccessible(true);
                ReflectionUtils.setField(field, existingStore, value);

            }
        });
        //with this place the editing is permanent
        storeRepository.save(existingStore);

        return Response.builder()
                .statusCode(HttpStatus.OK.value())
                .timeStamp(LocalDateTime.now())
                .message("store have been updated successfully")
                .build();
    }

    //this is where i implemented soft delete
    public Response deleteStore(Long id) {

        VendorStore store = storeRepository.findById(id)
                .orElseThrow(() -> new StoreDoesNotExist("this store does not exist please try again"));

       store.setDeleted(true);
       storeRepository.save(store);

        return Response.builder()
                .message("store have been deleted successfully after 30 days it will be totally gone")
                .timeStamp(LocalDateTime.now())
                .statusCode(HttpStatus.OK.value())
                .build();


    }
}
