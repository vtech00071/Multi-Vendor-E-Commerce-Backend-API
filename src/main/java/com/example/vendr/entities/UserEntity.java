package com.example.vendr.entities;

import com.example.vendr.enums.Roles;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 500)
    private String username;

    @Column(nullable = false, unique = true, length = 500)
    private String firstname;

    @Column(nullable = false, unique = true, length = 500)
    private String lastname;

    @Column(nullable = false, unique = true, length = 500)
    private String email;

    @Column(nullable = false, unique = false, length = 500)
    private String password;

    @Column(updatable = false, nullable = false)
    @Enumerated(EnumType.STRING)
    private Roles role;


    @Column(updatable = false, nullable = false)
    @CreationTimestamp
    private LocalDateTime createAt;

    @Column(nullable = false)
    @UpdateTimestamp
    private LocalDateTime lastModified;

    @Column(name = "is_deleted", nullable = false)
    private Boolean deleted = false;

    @Column(nullable = false)
    private Boolean isVerified;

    @JsonBackReference
    @OneToOne(mappedBy = "userEntity")
    private StoreEntity vendorStoreEntity;


    @OneToOne(mappedBy = "userEntity", orphanRemoval = true, cascade = CascadeType.REMOVE)
    @JsonManagedReference
    private OrderEntity orderEntity;

    @JsonManagedReference
    @OneToMany(mappedBy = "userEntity")
    private List<ProductReviewEntity> productReviewEntities;


    @JsonManagedReference
    @OneToMany(mappedBy = "userEntity")
    private List<ProductEntity> productEntities;


    @JsonBackReference
    @OneToOne(mappedBy = "userEntity", orphanRemoval = true)
    private CartEntity cartEntity;


    @OneToMany(mappedBy = "userEntity")
    @JsonManagedReference
    private List<CartItemEntity> cartItemEntities;


    @JsonManagedReference
    @OneToOne(mappedBy = "userEntity")
    private LocationEntity locationEntity;

    @Column(name = "location")
    private Boolean locationEnabled  = false;


    @Column(updatable = true, nullable = false)
    private Double longitude;

    @Column(updatable = true, nullable = false)
    private Double latitude;

}
