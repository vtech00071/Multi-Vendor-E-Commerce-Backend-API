package com.example.vendr.entities;

import com.example.vendr.enums.OrderStatus;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
@Builder
@AllArgsConstructor
@Data
@NoArgsConstructor
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    @Column(name = "order_id")
    private Long id;

    //what will happen is that it will save the role as a string
    @Column(name = "order_status")
    @Enumerated(value = EnumType.STRING)
    private OrderStatus orderStatus;


    @OneToOne
    @JsonBackReference
    @JoinColumn(name = "user_id" )
    private UserEntity userEntity;


    @OneToMany(mappedBy = "orderEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<OrderItemsEntity> orderItemsEntities = new ArrayList<>();


    @Column(name = "total_amount", precision = 19, scale = 2)
    private BigDecimal totalAmount;

    @Column(name = "shipping_address")
    private String shippingAddress;

    @Column(name = "is_cancelled")
    private boolean isCancelled = false;


    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "shipping_address_id", nullable = false, unique = true)
    private ShippingAddressEntity shippingAddressEntity;


    @Column(updatable = false, nullable = false)
    @CreationTimestamp
    private LocalDateTime createAt;


    @Column(nullable = false)
    @UpdateTimestamp
    private LocalDateTime lastModified;
}
