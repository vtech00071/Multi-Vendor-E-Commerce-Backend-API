package com.example.vendr.serviceImplement;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.ShippingAddressDtoForOrder;
import com.example.vendr.entities.*;
import com.example.vendr.enums.OrderStatus;
import com.example.vendr.exceptions.*;
import com.example.vendr.repositories.*;
import com.example.vendr.services.OrderService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Validated
@Service
@RequiredArgsConstructor
public class OrderServiceImp implements OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartItemRepository cartItemRepository;
    private final CartRepository cartRepository;

    @Transactional
    @Override
    public OrderEntity checkout(@Valid ShippingAddressDtoForOrder shippingAddressDtoForOrder, @NonNull UserDetails userDetails) {

        UserEntity userEntity = userRepository.findByUsernameAndDeletedFalse(userDetails.getUsername(), false)
                .orElseThrow(() -> new UsernameNotFoundException("this user does not exist "));


        ShippingAddressEntity shippingAddressEntity = ShippingAddressEntity.builder()
                .street(shippingAddressDtoForOrder.street())
                .city(shippingAddressDtoForOrder.city())
                .state(shippingAddressDtoForOrder.state())
                .postalCode(shippingAddressDtoForOrder.postalCode())
                .country(shippingAddressDtoForOrder.country())
                .phone(shippingAddressDtoForOrder.phone())
                .recipientName(shippingAddressDtoForOrder.recipientName())
                .build();

        OrderEntity orderEntity = new OrderEntity();
//        orderEntity.setShippingAddress(orderRequestDto.shippingAddress());
        orderEntity.setShippingAddressEntity(shippingAddressEntity);
        orderEntity.setUserEntity(userEntity);
        orderEntity.setOrderStatus(OrderStatus.PENDING);

        OrderEntity savedOrder = orderRepository.save(orderEntity);

        List<CartItemEntity> cartItemEntities = userEntity.getCartEntity().getCartItems();
        if (cartItemEntities.isEmpty()) {
            throw new EmptyCartRuntimeException("this cart is empty please add item to cart");

        }
        BigDecimal total = BigDecimal.ZERO;

        OrderItemsEntity orderItemsEntity = new OrderItemsEntity();

        for (CartItemEntity cartItemEntity : cartItemEntities) {
            if (cartItemEntity.getQuantity() > cartItemEntity.getProductEntity().getStockQuantity()) {
                throw new InsufficientStockException("Insufficient stock. Available quantity");
            }
            if (cartItemEntity.getProductEntity().isDisabled()) {
                throw new DisabledProductRuntimeException("sorry user this product is not available for now");
            }

            BigDecimal unitPrice = cartItemEntity.getProductEntity().getPrice();
            BigDecimal subtotal = subtotal = unitPrice.multiply(BigDecimal.valueOf(cartItemEntity.getProductEntity().getStockQuantity()));
            total = total.add(subtotal);

            orderItemsEntity.setOrderEntity(savedOrder);
            orderItemsEntity.setUnitPrice(unitPrice);
            orderItemsEntity.setSubTotal(subtotal);
            orderItemsEntity.setQuantity(cartItemEntity.getQuantity());
            orderItemsEntity.setProductEntity(cartItemEntity.getProductEntity());


            orderEntity.getOrderItemsEntities().add(orderItemsEntity);

            ProductEntity product = cartItemEntity.getProductEntity();
            int newProductQuantity = cartItemEntity.getProductEntity().getStockQuantity() - cartItemEntity.getQuantity();
            product.setStockQuantity(newProductQuantity);
            productRepository.save(product);

        }
        orderEntity.setTotalAmount(total);
        orderEntity.setOrderStatus(OrderStatus.CONFIRMED);
        orderRepository.save(orderEntity);

        CartEntity cart = userEntity.getCartEntity();

        cartItemEntities.clear();
        cartRepository.save(cart);

        return orderEntity;


    }


    @Override
    @Transactional
    public Response cancelOrder(UserDetails userDetails) {

        UserEntity userEntity = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("this username is invalid  does not exist"));

        if (userEntity.getOrderEntity().getOrderStatus().equals(OrderStatus.SHIPPED)) {
            throw new ShippedOrderRuntimeException("this order have been shipped you cannot cancel it");

        }
        if (userEntity.getOrderEntity().getOrderStatus().equals(OrderStatus.DELIVERED)) {
            throw new DeliveredOrderRuntimeException("this order have been delivered you cannot cancel it");
        }
        if (userEntity.getOrderEntity().getOrderStatus().equals(OrderStatus.CANCELLED)) {
            throw new RuntimeException("this order have already been cancelled before");
        }
        userEntity.getOrderEntity().setOrderStatus(OrderStatus.CANCELLED);
        userEntity.getOrderEntity().setCancelled(true);

        return Response.builder()
                .message("order cancelled successfully")
                .statusCode(HttpStatus.OK)
                .timeStamp(LocalDateTime.now())
                .build();

    }

    


}
