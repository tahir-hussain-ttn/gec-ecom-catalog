package com.husain707.reactive.growth.ecom.catalog.admin.mapper;

import com.husain707.reactive.growth.ecom.catalog.admin.dto.AttributeSetDto;
import com.husain707.reactive.growth.ecom.catalog.common.entity.AttributeSet;

public class AttributeSetMapper {

    public static AttributeSetDto toDto(AttributeSet entity) {
        return new AttributeSetDto(entity.getAttributeSetId(), entity.getName());
    }

    public static AttributeSet toEntity(AttributeSetDto dto) {
        AttributeSet entity = new AttributeSet();
        entity.setAttributeSetId(dto.getId());
        entity.setName(dto.getName());
        return entity;
    }
}