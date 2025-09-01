package com.husain707.reactive.growth.ecom.catalog.common.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("product_category_map")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductCategoryMap {
    @Column("product_category_map_id")
    private Long productCategoryMapId;
    @Column("product_id")
    private Long productId;
    @Column("category_id")
    private Long categoryId;
}