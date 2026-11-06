package com.example.multi_vendor_ecommerce_api.repositories;

import com.example.multi_vendor_ecommerce_api.entity.VendorStore;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StoreRepository extends JpaRepository<VendorStore,Long> {
    List<VendorStore> findByDeletedFalse();
    Optional<VendorStore> findByIdAndDeletedFalse(Long id);
}
