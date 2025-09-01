package com.husain707.reactive.growth.ecom.catalog.common.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

@Table("product_attribute_value_numeric_map")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductAttributeValueNumericMap {
    @Id
    @Column("product_attribute_value_numeric_map_id")
    private Long productAttributeValueNumericMapId;
    @Column("product_id")
    private Long productId;
    @Column("attribute_id")
    private Long attributeId;
    @Column("attribute_value")
    private BigDecimal attributeValue;
}