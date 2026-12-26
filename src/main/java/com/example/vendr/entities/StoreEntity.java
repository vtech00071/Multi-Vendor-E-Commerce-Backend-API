package com.example.vendr.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
@Entity

public class StoreEntity {
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;
    @Column(
            nullable = false,
            unique = true,
            length = 500
    )
    private String name;

    @Column(
            nullable = false,
            unique = true,
            length = 500
    )
    private String description;

    @Column(nullable = false)
    @CreationTimestamp
    private LocalDateTime createAt;

    @Column(nullable = false)
    @UpdateTimestamp
    private LocalDateTime lastModified;


    @Column(name = "is_deleted", nullable = false)
    private boolean deleted = false;

    //this is where we have all the jpa relationships

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    @JsonManagedReference
    private UserEntity userEntity;


    @JsonManagedReference
    @OneToMany
    @JoinColumn(name = "product_id")
    private List<ProductEntity> product;

}
