package com.example.vendr.serviceImplement;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.ProductReviewCreationDto;
import com.example.vendr.dtos.response.ProductReviewResponseDto;
import com.example.vendr.entities.OrderItemsEntity;
import com.example.vendr.entities.ProductEntity;
import com.example.vendr.entities.ProductReviewEntity;
import com.example.vendr.entities.UserEntity;
import com.example.vendr.exceptions.InvalidRatingRuntimeException;
import com.example.vendr.exceptions.NotPurchasedRuntimeException;
import com.example.vendr.exceptions.ProductDoesNotExistRuntimeException;
import com.example.vendr.mappers.ProductReviewResponseDtoMapper;
import com.example.vendr.repositories.OrderItemRepository;
import com.example.vendr.repositories.ProductRepository;
import com.example.vendr.repositories.ProductReviewRepository;
import com.example.vendr.repositories.UserRepository;
import com.example.vendr.services.ProductReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductReviewServiceServiceImpl implements ProductReviewService {

    private final ProductReviewRepository productReviewRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final ProductReviewResponseDtoMapper productReviewResponseDtoMapper;
    private final OrderItemRepository orderItemRepository;

    @Override
    public Response createReview(ProductReviewCreationDto productReviewCreationDto, UserDetails userDetails) {

        //i should be able to use pattern to check this
        if (productReviewCreationDto.rating() < 1 || productReviewCreationDto.rating() > 5) {
            throw new InvalidRatingRuntimeException("rating cannot be less then 1 or greater than 5");

        }
        ProductEntity productEntity = productRepository.findById(productReviewCreationDto.product_id())
                .orElseThrow(() -> new ProductDoesNotExistRuntimeException("this product does not exist please try again"));


        UserEntity userEntity = userRepository.findByUsernameAndDeletedFalse(userDetails.getUsername(), false)
                .orElseThrow(()->  new UsernameNotFoundException("this user does not exist please try again"));

        Optional<OrderItemsEntity> isPurchased = orderItemRepository.findByUserEntityAndProductEntity(userEntity,productEntity);
        if (isPurchased.isEmpty()){
            throw new NotPurchasedRuntimeException("you cannot review a product that you have not purchased");
        }

        ProductReviewEntity productReviewEntity = ProductReviewEntity
                .builder()
                .comment(productReviewCreationDto.comment())
                .rating(productReviewCreationDto.rating())
                .productEntity(productEntity)
                .userEntity(userEntity)
                .build();

        productReviewRepository.save(productReviewEntity);

        return Response.builder()
                .message("success")
                .statusCode(HttpStatus.CREATED)
                .timeStamp(LocalDateTime.now())
                .build();
    }

    @Override
    public List<ProductReviewResponseDto> getAllReviews() {

        return productReviewRepository.findAll().stream().map(productReviewResponseDtoMapper).toList();

    }


    //we can also delete all the reviews too if we want to delete that
}
