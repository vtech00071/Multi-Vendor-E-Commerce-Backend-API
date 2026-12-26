package com.example.vendr.serviceImplement;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.CategoryCreationDto;
import com.example.vendr.entities.CategoryEntity;
import com.example.vendr.exceptions.CategoriesDoesNotExist;
import com.example.vendr.repositories.CategoryRepository;
import com.example.vendr.repositories.UserRepository;
import com.example.vendr.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;


    @Override
    public Response createCategory(CategoryCreationDto categoryCreationDto) {

        CategoryEntity categoryEntity = CategoryEntity.builder()
                .categoryName(categoryCreationDto.categoryName())
                .categoryDescription(categoryCreationDto.description())
                .build();

        categoryRepository.save(categoryEntity);

        return Response.builder()
                .message("success")
                .statusCode(HttpStatus.OK)
                .timeStamp(LocalDateTime.now())
                .build();

    }



    @Override
    public Response updateName(CategoryCreationDto categoryCreationDto, Long id) {
        CategoryEntity categoryEntity = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoriesDoesNotExist("category not found"));

        categoryEntity.setCategoryName(categoryCreationDto.categoryName());

        categoryRepository.save(categoryEntity);
        return Response.builder()
                .message("success")
                .statusCode(HttpStatus.OK)
                .timeStamp(LocalDateTime.now())
                .build();

    }

    @Override
    public Response updateDescription(CategoryCreationDto categoryCreationDto, Long id) {
        CategoryEntity categoryEntity = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoriesDoesNotExist("category not found"));

        categoryEntity.setCategoryDescription(categoryCreationDto.description());

        categoryRepository.save(categoryEntity);
        return Response.builder()
                .message("success")
                .statusCode(HttpStatus.OK)
                .timeStamp(LocalDateTime.now())
                .build();
    }


}
