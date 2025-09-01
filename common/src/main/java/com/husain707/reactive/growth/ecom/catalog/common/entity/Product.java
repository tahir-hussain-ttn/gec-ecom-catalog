package com.husain707.reactive.growth.ecom.catalog.common.entity;

import com.husain707.reactive.growth.ecom.catalog.common.enums.ProductType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @Column("product_id")
    private Long productId;

    @Column("product_type")
    private ProductType productType;

    @Column("attribute_set_id")
    private Integer attributeSetId;

    @Column("brand_id")
    private Integer brandId;

    private String name;

    private String sku;
}