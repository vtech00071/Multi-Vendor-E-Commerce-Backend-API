package com.example.vendr.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
@Entity
public class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name = "category_name", length = 200)
    private String categoryName;

    @Column(nullable = false, name = "category_description", length = 500)
    private String categoryDescription;

    @CreationTimestamp
    @Column(nullable = false)
    private LocalDateTime createAt;

    @OneToMany(mappedBy = "category")
    @JsonManagedReference
    private List<ProductEntity> productEntityList;


}
