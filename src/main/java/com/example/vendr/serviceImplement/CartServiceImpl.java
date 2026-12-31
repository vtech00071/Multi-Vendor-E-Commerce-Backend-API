package com.example.vendr.serviceImplement;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.CartItemCreationDto;
import com.example.vendr.entities.CartEntity;
import com.example.vendr.entities.CartItemEntity;
import com.example.vendr.entities.ProductEntity;
import com.example.vendr.entities.UserEntity;
import com.example.vendr.exceptions.DisabledProductRuntimeException;
import com.example.vendr.exceptions.InsufficientStockException;
import com.example.vendr.exceptions.ProductDoesNotExistRuntimeException;
import com.example.vendr.repositories.CartItemRepository;
import com.example.vendr.repositories.CartRepository;
import com.example.vendr.repositories.ProductRepository;
import com.example.vendr.repositories.UserRepository;
import com.example.vendr.services.CartService;
import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Data
@Validated
public class CartServiceImpl implements CartService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final JwtService jwtService;

    private static final Log LOG = LogFactory.getLog(CartServiceImpl.class);
    private final CartEntity cartEntity;

    @Override
    public Response createCart(@Valid CartItemCreationDto cartItemCreationDto, UserDetails userDetails) {
        UserEntity userEntity = userRepository.findByUsernameAndDeletedFalse(userDetails.getUsername(), false)
                .orElseThrow(() -> new UsernameNotFoundException("this user does not exist "));

        if (userEntity.getCartEntity() == null) {
            return createNewCartAndAddItem(cartItemCreationDto, userEntity);
        }
        return addCartItems(cartItemCreationDto, userEntity);

    }


    private ProductEntity validateAndGetProduct(CartItemCreationDto itemCreationDto) {
        ProductEntity product = productRepository.findById(itemCreationDto.product_id())
                .orElseThrow(() -> new ProductDoesNotExistRuntimeException("Product does not exist."));

        if (product.getDisabled()) {
            throw new DisabledProductRuntimeException("This product is currently not available. Please try another product.");
        }

        CartItemEntity cartItemEntity = cartItemRepository.findByProductEntity(product);

        if (cartItemEntity != null) {
            if (cartItemEntity.getQuantity() + itemCreationDto.quantity() > product.getStockQuantity()) {
                throw new InsufficientStockException("Insufficient stock. Available quantity: " + product.getStockQuantity());
            }

        }

        if (itemCreationDto.quantity() > product.getStockQuantity()) {
            throw new InsufficientStockException("Insufficient stock. Available quantity: " + product.getStockQuantity());
        }
        return product;
    }


    private Response createNewCartAndAddItem(@Valid CartItemCreationDto cartItemCreationDto, UserEntity userEntity) {
        CartEntity cartEntity = new CartEntity();
        ProductEntity productEntity = validateAndGetProduct(cartItemCreationDto);

        cartEntity.setUserEntity(userEntity);
        cartRepository.save(cartEntity);


        CartItemEntity cartItemEntity = new CartItemEntity();

        return saveCart(cartEntity, cartItemEntity, cartItemCreationDto, productEntity);
    }

    private Response saveCart(CartEntity cartEntity, CartItemEntity cartItemEntity, CartItemCreationDto cartItemCreationDto, ProductEntity productEntity) {

        cartItemEntity.setQuantity(cartItemCreationDto.quantity());
        cartItemEntity.setCartEntity(cartEntity);
        cartItemEntity.setProductEntity(productEntity);

        cartEntity.getCartItems().add(cartItemEntity);

        cartRepository.save(cartEntity);

        return Response.builder()
                .message("new cart cart created and item added successfully")
                .statusCode(HttpStatus.OK)
                .timeStamp(LocalDateTime.now())
                .build();

    }


    private Response addCartItems(@Valid CartItemCreationDto cartItemCreationDto, UserEntity userEntity) {

        CartEntity cartEntity = userEntity.getCartEntity();
        ProductEntity productEntity = validateAndGetProduct(cartItemCreationDto);
        CartItemEntity existingCartItem = cartItemRepository.findByProductEntity(productEntity);
        if (existingCartItem != null) {
            return cartItemAlreadyExist(cartEntity, existingCartItem, cartItemCreationDto);
        }


        CartItemEntity cartItemEntity = new CartItemEntity();
        return saveCart(cartEntity, cartItemEntity, cartItemCreationDto, productEntity);

    }

    private Response cartItemAlreadyExist(CartEntity cartEntity, CartItemEntity existingCartItem, @Valid CartItemCreationDto cartItemCreationDto) {

        existingCartItem.setQuantity(existingCartItem.getQuantity() + cartItemCreationDto.quantity());
        cartRepository.save(cartEntity);
        return Response.builder()
                .message("cart item added successfully")
                .statusCode(HttpStatus.OK)
                .timeStamp(LocalDateTime.now())
                .build();

    }


}




