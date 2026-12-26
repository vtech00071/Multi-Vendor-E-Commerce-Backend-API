package com.example.vendr.services;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.ShippingAddressDtoForOrder;
import com.example.vendr.entities.OrderEntity;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.UserDetails;

public interface OrderService {
    @Transactional
    OrderEntity checkout(@Valid ShippingAddressDtoForOrder shippingAddressDtoForOrder, @NonNull UserDetails userDetails);

    Response cancelOrder( UserDetails userDetails);
}
