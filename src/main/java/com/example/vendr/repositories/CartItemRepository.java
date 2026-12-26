package com.example.vendr.repositories;

import com.example.vendr.entities.CartEntity;
import com.example.vendr.entities.CartItemEntity;
import com.example.vendr.entities.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItemEntity,Long > {
 CartItemEntity findByCartEntityAndProductEntity(CartEntity cartEntity, ProductEntity productEntity);

//    CartItemEntity findByCartEntityIdAndProductEntityId(Long cartEntity_id, Long productEntity_id);


//    CartItemEntity findByProductId(Long id);

    CartItemEntity findByProductEntity(ProductEntity productEntity);
}
