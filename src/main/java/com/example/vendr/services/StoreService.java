package com.example.vendr.services;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.StoreRegistrationDto;
import com.example.vendr.dtos.response.StoreResponseDto;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;

public interface StoreService {
    Response registerStore(@Valid StoreRegistrationDto storeRegistrationDto);
    List<StoreResponseDto> getAllStores();
    StoreResponseDto getStoreById(Long id);
    Response updateStoreName(Long id, StoreRegistrationDto newName);
    Response updateStoreDescription(Long id, StoreRegistrationDto newDescription);
    Response updateStore(Long id, Map<String, Object> updatedStoreInfo);
    Response deleteStore(Long id);

}
