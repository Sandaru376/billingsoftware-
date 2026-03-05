package com.example.billingsoftwareversion2.controller;

import com.example.billingsoftwareversion2.dto.CategoryRequest;
import com.example.billingsoftwareversion2.dto.CategoryResponse;
import com.example.billingsoftwareversion2.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse addCategory(@RequestBody CategoryRequest request) {
        return categoryService.add(request);
    }
}