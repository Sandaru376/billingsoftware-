package com.example.billingsoftwareversion2.service;


import com.example.billingsoftwareversion2.dto.CategoryRequest;
import com.example.billingsoftwareversion2.dto.CategoryResponse;

public interface CategoryService {

    CategoryResponse add(CategoryRequest request);
}
