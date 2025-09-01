package com.husain707.reactive.growth.ecom.catalog.common.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("brand")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Brand {

    @Id
    @Column("brand_id")
    private Long brandId;

    private String name;

    private String description;
}