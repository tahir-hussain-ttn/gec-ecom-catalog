package com.husain707.reactive.growth.ecom.catalog.common.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("attribute_values_text")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttributeValueText {

    @Column("attribute_id")
    private Long attributeId;

    @Column("attribute_value")
    private String attributeValue;
}