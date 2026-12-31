package com.example.vendr.services;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.ProductCreationDto;
import com.example.vendr.dtos.response.ProductResponseDto;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

public interface ProductService {

    Response createProduct(ProductCreationDto productCreationDto, UserDetails userDetails);
    List<ProductResponseDto> getPhonesCategory(String category);
    List<ProductResponseDto>  getProductsByPrice(double minPrice, double maxPrice);
    List<ProductResponseDto> getProductsByStore(Long storeId);
    List<ProductResponseDto> sortProduct(String sortBy, String direction);

    List<ProductResponseDto> getAllProducts();
}
