package com.husain707.reactive.growth.ecom.catalog.admin.service;

import com.husain707.reactive.growth.ecom.catalog.admin.dto.CategoryRequestDto;
import com.husain707.reactive.growth.ecom.catalog.admin.dto.CategoryResponseDto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CategoryService {

    Mono<CategoryResponseDto> createCategory(CategoryRequestDto categoryRequestDto);

    Mono<CategoryResponseDto> getCategoryById(Long categoryId);

    Flux<CategoryResponseDto> getAllCategories();

    Mono<CategoryResponseDto> updateCategory(Long categoryId, CategoryRequestDto categoryRequestDto);

    Mono<Void> deleteCategory(Long categoryId);
}