package com.example.vendr.serviceImplement;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.ProductCreationDto;
import com.example.vendr.dtos.response.ProductResponseDto;
import com.example.vendr.entities.CategoryEntity;
import com.example.vendr.entities.ProductEntity;
import com.example.vendr.entities.StoreEntity;
import com.example.vendr.entities.UserEntity;
import com.example.vendr.exceptions.CategoriesDoesNotExist;
import com.example.vendr.exceptions.InvalidSortingRuntimeException;
import com.example.vendr.exceptions.StoreDoesNotExist;
import com.example.vendr.mappers.ProductDtoMapper;
import com.example.vendr.repositories.CategoryRepository;
import com.example.vendr.repositories.ProductRepository;
import com.example.vendr.repositories.StoreRepository;
import com.example.vendr.repositories.UserRepository;
import com.example.vendr.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final StoreRepository storeRepository;
    private final ProductDtoMapper productDtoMapper;
    private final UserRepository userRepository;

    @Override
    public Response createProduct(ProductCreationDto productCreationDto, UserDetails userDetails) {

        CategoryEntity categoryEntity = categoryRepository.findById(productCreationDto.category_id())
                .orElseThrow(() -> new CategoriesDoesNotExist("category  not found"));

        UserEntity vendor = userRepository.findByUsernameAndDeletedFalse(userDetails.getUsername(),false)
                .orElseThrow(()-> new UsernameNotFoundException("invalid username please try again "));


        ProductEntity productEntity = ProductEntity.builder()
                .productName(productCreationDto.productName())
                .description(productCreationDto.description())
                .price(productCreationDto.price())
                .stockQuantity(productCreationDto.stockQuantity())
                .category(categoryEntity)
                .vendorStoreEntity(vendor.getVendorStoreEntity()).userEntity(vendor)
                .build();

        productRepository.save(productEntity);

        return Response.builder()
                .message("success")
                .statusCode(HttpStatus.OK)
                .timeStamp(LocalDateTime.now())
                .build();
    }

    @Override
    public List<ProductResponseDto> getPhonesCategory(String category) {

        return productRepository
                .findProductEntityByCategoryName(category)
                .stream()
                .map(productDtoMapper)
                .toList();
    }

    @Override
    public List<ProductResponseDto> getProductsByPrice(double minPrice, double maxPrice) {
        return productRepository
                .getProductsByPrice(minPrice, maxPrice)
                .stream()
                .map(productDtoMapper)
                .toList();
    }

    @Override
    public List<ProductResponseDto> getProductsByStore(Long storeId) {
        return productRepository
                .getProductEntitiesByVendorStoreEntity_Id(storeId)
                .stream()
                .map(productDtoMapper)
                .toList();
    }

    @Override
    public List<ProductResponseDto> sortProduct(String sortBy, String direction) {
        if (direction.strip().equalsIgnoreCase("asc")) {
            return productRepository
                    .findProductEntityBySortingAsc(sortBy)
                    .stream()
                    .map(productDtoMapper)
                    .toList();
        }
        if (direction.strip().equalsIgnoreCase("desc")) {
            return productRepository
                    .findProductEntityBySortingDesc(sortBy)
                    .stream()
                    .map(productDtoMapper)
                    .toList();
        }
        throw new InvalidSortingRuntimeException("invalid sorting direction please try again");

    }

    @Override
    public List<ProductResponseDto> getAllProducts() {
        return productRepository
                .findAll()
                .stream()
                .map(productDtoMapper)
                .toList();
    }
}
