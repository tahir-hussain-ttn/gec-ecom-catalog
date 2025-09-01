package com.husain707.reactive.growth.ecom.catalog.common.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("brand_category_map")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BrandCategoryMap {
    @Id
    @Column("brand_category_map_id")
    private Long brandCategoryMapId;
    @Column("brand_id")
    private Long brandId;
    @Column("category_id")
    private Long categoryId;
}