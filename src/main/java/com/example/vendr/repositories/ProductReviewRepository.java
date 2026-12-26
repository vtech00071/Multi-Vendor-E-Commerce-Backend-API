package com.example.vendr.repositories;

import com.example.vendr.entities.ProductReviewEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductReviewRepository  extends JpaRepository<ProductReviewEntity,Long> {
}
