package com.example.vendr.serviceImplement;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.response.ProductResponseDto;
import com.example.vendr.dtos.response.UsersResponse;
import com.example.vendr.entities.OrderEntity;
import com.example.vendr.entities.ProductEntity;
import com.example.vendr.entities.UserEntity;
import com.example.vendr.exceptions.ProductDoesNotExistRuntimeException;
import com.example.vendr.mappers.ProductDtoMapper;
import com.example.vendr.mappers.UserDtoMapper;
import com.example.vendr.repositories.OrderRepository;
import com.example.vendr.repositories.ProductRepository;
import com.example.vendr.repositories.UserRepository;
import com.example.vendr.services.AdminService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class AdminServiceImpl implements AdminService {


    private final UserRepository userRepository;
    private final UserDtoMapper userDtoMapper;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final ProductDtoMapper productDtoMapper;


    @Override
    public List<UsersResponse> getAllUsers() {
        return userRepository
                .findAllVerifiedNonDeletedUsers()
                .stream()
                .map(userDtoMapper)
                .toList();
    }


    @Override
    public List<OrderEntity> getAllOrders() {
        return orderRepository.findAll();
    }


    @Override
    public List<ProductResponseDto> getAllProducts() {
        return productRepository
                .findAll()
                .stream()
                .map(productDtoMapper)
                .toList();
    }

    @Override
    public Response disableAProduct(Long id) {
        ProductEntity productEntity = productRepository.findById(id)
                .orElseThrow(() -> new ProductDoesNotExistRuntimeException("this products does not exist"));

        if (productEntity.getDisabled()) {
            throw new RuntimeException("this product have already been disabled");
        }

        productEntity.setDisabled(false);
        productRepository.save(productEntity);

        return Response.builder()
                .message(productEntity.getProductName() + " have been disabled successfully")
                .timeStamp(LocalDateTime.now())
                .statusCode(HttpStatus.GONE)
                .build();
    }

    @Override
    public Response disableAUser(Long id) {
        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new ProductDoesNotExistRuntimeException("this products does not exist"));

        if (userEntity.getDeleted()) {
            throw new RuntimeException("this product have already been disabled");
        }

        userEntity.setDeleted(false);
        userRepository.save(userEntity);

        return Response.builder()
                .message(userEntity.getUsername() + " have been disabled successfully")
                .timeStamp(LocalDateTime.now())
                .statusCode(HttpStatus.GONE)
                .build();
    }


}
