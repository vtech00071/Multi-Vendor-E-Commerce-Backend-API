package com.example.vendr.repositories;

import com.example.vendr.entities.OrderEntity;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository  extends JpaRepository<OrderEntity,Long> {
   void deleteById(@NonNull Long id);

    void deleteByUserEntityId(Long userEntityId);
}
