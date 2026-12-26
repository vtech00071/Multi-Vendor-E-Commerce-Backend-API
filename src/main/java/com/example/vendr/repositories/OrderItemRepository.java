package com.example.vendr.repositories;

import com.example.vendr.entities.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItemsEntity , Long> {
    Optional<OrderItemsEntity> findByUserEntityAndProductEntity(UserEntity userEntity, ProductEntity productEntity);
}
