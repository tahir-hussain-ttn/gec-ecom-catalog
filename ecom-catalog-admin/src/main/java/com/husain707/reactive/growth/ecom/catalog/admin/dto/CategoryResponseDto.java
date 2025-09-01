package com.husain707.reactive.growth.ecom.catalog.admin.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CategoryResponseDto {

    private Long categoryId;

    private String name;

    private Long parentCategoryId;

    private String parentCategoryChain;

    private Integer level;

    private String description;

    private String metaTitle;

    private String metaDescription;

    private String metaKeywords;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}