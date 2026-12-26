package com.example.vendr.repositories;

import com.example.vendr.entities.StoreEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StoreRepository extends JpaRepository<StoreEntity,Long> {
    List<StoreEntity> findByDeletedFalse();
    Optional<StoreEntity> findByIdAndDeletedFalse(Long id);
}
