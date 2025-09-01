package com.husain707.reactive.growth.ecom.catalog.admin.repository;

import com.husain707.reactive.growth.ecom.catalog.common.entity.AttributeSet;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AttributeSetRepository extends ReactiveCrudRepository<AttributeSet, Long> {
}