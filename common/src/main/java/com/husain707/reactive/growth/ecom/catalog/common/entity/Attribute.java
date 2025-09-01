package com.husain707.reactive.growth.ecom.catalog.common.entity;

import com.husain707.reactive.growth.ecom.catalog.common.enums.InputDataType;
import com.husain707.reactive.growth.ecom.catalog.common.enums.InputType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("attributes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Attribute {

    @Id
    @Column("attribute_id")
    private Long attributeId;

    @Column("attribute_key")
    private String attributeKey;

    private String label;

    @Column("is_required")
    private Boolean isRequired;

    @Column("is_filterable")
    private Boolean isFilterable;

    @Column("is_searchable")
    private Boolean isSearchable;

    @Column("input_type")
    private InputType inputType;

    @Column("input_data_type")
    private InputDataType inputDataType;
}