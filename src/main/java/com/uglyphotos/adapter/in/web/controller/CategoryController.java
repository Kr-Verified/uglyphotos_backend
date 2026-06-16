package com.uglyphotos.adapter.in.web.controller;

import com.uglyphotos.adapter.in.web.dto.request.CreateCategoryRequest;
import com.uglyphotos.adapter.in.web.dto.response.CategoryResponse;
import com.uglyphotos.application.category.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/admin/categories")
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse create(@Valid @RequestBody CreateCategoryRequest request) {
        return CategoryResponse.from(categoryService.create(
                request.name(),
                request.description(),
                request.contentType(),
                request.sensitivity()
        ));
    }

    @GetMapping("/categories")
    public List<CategoryResponse> list() {
        return categoryService.findAllActive().stream()
                .map(CategoryResponse::from)
                .toList();
    }

    @GetMapping("/categories/{categoryId}")
    public CategoryResponse get(@PathVariable UUID categoryId) {
        return CategoryResponse.from(categoryService.get(categoryId));
    }
}
