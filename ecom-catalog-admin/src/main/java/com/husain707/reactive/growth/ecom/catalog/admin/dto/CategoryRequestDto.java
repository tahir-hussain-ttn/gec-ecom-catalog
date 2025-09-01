package com.husain707.reactive.growth.ecom.catalog.admin.dto;

import lombok.Data;

@Data
public class CategoryRequestDto {

    private String name;

    private Long parentCategoryId;

    private String description;

    private String metaTitle;

    private String metaDescription;

    private String metaKeywords;

}