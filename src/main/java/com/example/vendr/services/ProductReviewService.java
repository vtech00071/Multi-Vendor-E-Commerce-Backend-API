package com.example.vendr.services;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.ProductReviewRequestDto;
import com.example.vendr.dtos.response.ProductReviewResponseDto;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

public interface ProductReviewService {

    Response createReview(ProductReviewRequestDto productReviewRequestDto, UserDetails userDetails);

    List<ProductReviewResponseDto> getAllReviews();
}
