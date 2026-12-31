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

import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
@Builder
@AllArgsConstructor
@Data
@NoArgsConstructor
public class OrderItemsEntity {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;


    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "order_id")
    private OrderEntity orderEntity;


    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "product_id")
    private ProductEntity productEntity;


    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "unit_price" , precision = 19, scale = 2)
    private BigDecimal unitPrice;


    @Column(name = "sub_total" , precision = 19, scale = 2)
    private BigDecimal subTotal;


    @Column(updatable = false, nullable = false)
    @CreationTimestamp
    private LocalDateTime createAt;


    @Column(nullable = false)
    @UpdateTimestamp
    private LocalDateTime lastModified;

    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "user_id")
    private UserEntity userEntity;

}
