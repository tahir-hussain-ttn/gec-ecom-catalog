package com.husain707.reactive.growth.ecom.catalog.admin.repository;

import com.husain707.reactive.growth.ecom.catalog.common.entity.Category;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends ReactiveCrudRepository<Category, Long> {
}