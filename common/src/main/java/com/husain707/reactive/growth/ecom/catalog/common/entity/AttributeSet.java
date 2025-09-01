package com.husain707.reactive.growth.ecom.catalog.common.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("attribute_sets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttributeSet {

    @Id
    @Column("attribute_set_id")
    private Long attributeSetId;

    private String name;
}