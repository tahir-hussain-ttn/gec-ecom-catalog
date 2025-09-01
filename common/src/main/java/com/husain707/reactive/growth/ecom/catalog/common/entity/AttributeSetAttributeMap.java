package com.husain707.reactive.growth.ecom.catalog.common.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("attribute_set_attribute_map")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttributeSetAttributeMap {
    @Id
    @Column("attribute_set_attribute_map_id")
    private Long attributeSetAttributeMapId;
    @Column("attribute_id")
    private Long attributeId;
    @Column("attribute_set_id")
    private Long attributeSetId;
}