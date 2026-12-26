package com.example.vendr.controllers;

import com.example.vendr.dtos.request.CategoryCreationDto;
import com.example.vendr.services.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/category/v1")
public class CategoriesController {

    private final CategoryService categoryService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createCategories(@Valid @RequestBody CategoryCreationDto categoryCreationDto) {
        return ResponseEntity.ok(categoryService.createCategory(categoryCreationDto));
    }

    @PatchMapping("/edit-categories/name/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateName(@Valid @RequestBody CategoryCreationDto categoryCreationDto, @PathVariable Long id) {
        return ResponseEntity.ok(categoryService.updateName(categoryCreationDto, id));
    }

    @PatchMapping("/edit-categories/description/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateDescription(@Valid @RequestBody CategoryCreationDto categoryCreationDto, @PathVariable Long id) {
        return ResponseEntity.ok(categoryService.updateDescription(categoryCreationDto, id));
    }
    
}

