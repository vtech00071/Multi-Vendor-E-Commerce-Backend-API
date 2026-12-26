package com.example.vendr.repositories;

import com.example.vendr.entities.CategoryEntity;
import com.example.vendr.entities.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    @Query("select p  from ProductEntity p  inner join  p.category c where  c.categoryName = :category ")
    List<ProductEntity> findProductEntityByCategoryName(String category);

    @Query("select p from ProductEntity  p where p.price  > :minPrice  and p.price < :maxPrice")
    List<ProductEntity> getProductsByPrice(double minPrice, double maxPrice);

    List<ProductEntity> getProductEntitiesByVendorStoreEntity_Id(Long vendorStoreEntityId);

    @Query("select p from ProductEntity  p order by :sortBy ")
    List<ProductEntity> findProductEntityBySortingAsc(String sortBy);

    @Query("select p from ProductEntity  p order by :sortBy ")
    List<ProductEntity> findProductEntityBySortingDesc(String sortBy);
}
