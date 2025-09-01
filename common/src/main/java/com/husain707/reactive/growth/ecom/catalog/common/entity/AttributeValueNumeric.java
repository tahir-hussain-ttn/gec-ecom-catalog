package com.husain707.reactive.growth.ecom.catalog.common.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

@Table("attribute_values_numeric")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttributeValueNumeric {

    @Column("attribute_id")
    private Long attributeId;

    @Column("attribute_value")
    private BigDecimal attributeValue;
}