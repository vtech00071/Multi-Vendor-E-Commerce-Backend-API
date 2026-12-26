package com.example.vendr.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
@Entity
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_name", nullable = false, unique = true, length = 500)
    private String productName;

    @Column(nullable = false, unique = true, length = 500)
    private String description;

    @Column(name = "price" , precision = 19, scale = 2)
    private BigDecimal price;

    @Column(nullable = false, length = 500)
    private int stockQuantity;

    @Column(updatable = false, nullable = false)
    @CreationTimestamp
    private LocalDateTime createAt;

    @Column(nullable = false)
    @UpdateTimestamp
    private LocalDateTime lastModified;

    @Column(nullable = false)
    private boolean disabled = false;

    @JsonManagedReference
    @ManyToOne
    @JoinColumn(name = "category_id", referencedColumnName = "id")
    private CategoryEntity category;

    @JsonManagedReference
    @ManyToOne
    @JoinColumn(name = "vendor_id", referencedColumnName = "id")
    private StoreEntity vendorStoreEntity;


    @OneToMany(mappedBy = "productEntity")
    @JsonBackReference
    private List<ProductReviewEntity> productReviewEntities;

    @JsonManagedReference
    @ManyToOne
    @JoinColumn(name = "user_entity_id", referencedColumnName = "id")
    private UserEntity userEntity;

    @JsonManagedReference
    @ManyToOne
    @JoinColumn(name = "cart_id")
    private CartEntity cartEntity;

}
