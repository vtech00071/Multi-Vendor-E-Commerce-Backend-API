package com.example.vendr.services;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.CategoryCreationDto;
import jakarta.validation.Valid;

public interface CategoryService {

    Response createCategory(CategoryCreationDto categoryCreationDto);
    Response updateName(CategoryCreationDto categoryCreationDto, Long id);
    Response updateDescription(CategoryCreationDto categoryCreationDto, Long id);

}
