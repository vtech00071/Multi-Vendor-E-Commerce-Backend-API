package com.example.vendr.services;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.response.ProductResponseDto;
import com.example.vendr.dtos.response.UsersResponse;
import com.example.vendr.entities.OrderEntity;

import java.util.List;

public interface AdminService {
    List<UsersResponse> getAllUsers();

    List<OrderEntity> getAllOrders();

    List<ProductResponseDto> getAllProducts();

    Response disableAProduct(Long id);

    Response disableAUser(Long id);
}
