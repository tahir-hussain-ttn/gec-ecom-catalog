package com.husain707.reactive.growth.ecom.catalog.admin.service.impl;

import com.husain707.reactive.growth.ecom.catalog.admin.dto.CategoryRequestDto;
import com.husain707.reactive.growth.ecom.catalog.admin.dto.CategoryResponseDto;
import com.husain707.reactive.growth.ecom.catalog.admin.exception.ResourceNotFoundException;
import com.husain707.reactive.growth.ecom.catalog.admin.repository.CategoryRepository;
import com.husain707.reactive.growth.ecom.catalog.admin.kafka.CategoryKafkaProducer;
import com.husain707.reactive.growth.ecom.catalog.admin.kafka.payload.CategoryEventData;
import com.husain707.reactive.growth.ecom.catalog.admin.kafka.payload.CategoryEventPayload;
import com.husain707.reactive.growth.ecom.catalog.admin.kafka.payload.EventType;
import com.husain707.reactive.growth.ecom.catalog.admin.service.CategoryService;
import com.husain707.reactive.growth.ecom.catalog.admin.service.IdGenerator;
import com.husain707.reactive.growth.ecom.catalog.common.entity.Category;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.redis.core.ReactiveRedisOperations;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@AllArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private static final String CATEGORIES_CACHE_KEY = "categories";

    private final CategoryRepository repository;
    private final IdGenerator idGenerator;
    private final ReactiveRedisOperations<String, String> redisOperations;
    private final CategoryKafkaProducer kafkaProducer;

    @Override
    public Mono<CategoryResponseDto> createCategory(CategoryRequestDto requestDto) {
        final long newCategoryId = idGenerator.newId();

        Mono<Category> parentCategoryMono = Mono.justOrEmpty(requestDto.getParentCategoryId())
                .flatMap(parentId -> repository.findById(parentId)
                        .switchIfEmpty(Mono.error(new ResourceNotFoundException("Parent category not found with id: " + parentId))));

        return parentCategoryMono
                .map(parent -> {
                    Category category = new Category();
                    category.setLevel(parent.getLevel() + 1);
                    category.setParentCategoryId(parent.getCategoryId());
                    category.setParentCategoryChain(parent.getParentCategoryChain() + ">" + newCategoryId);
                    return category;
                })
                .defaultIfEmpty(new Category()) // If no parent ID was provided, start with an empty category
                .flatMap(category -> {
                    if (category.getLevel() == null) { // This indicates it's a root category (level 1)
                        category.setLevel(1);
                        category.setParentCategoryId(null);
                        category.setParentCategoryChain(String.valueOf(newCategoryId));
                    }
                    category.setCategoryId(newCategoryId);
                    category.setName(requestDto.getName());
                    category.setDescription(requestDto.getDescription());
                    category.setMetaTitle(requestDto.getMetaTitle());
                    category.setMetaDescription(requestDto.getMetaDescription());
                    category.setMetaKeywords(requestDto.getMetaKeywords());
                    category.setCreatedAt(LocalDateTime.now());
                    category.setUpdatedAt(LocalDateTime.now());

                    category.setIsNew(true);
                    return repository.save(category)
                            .flatMap(savedCategory ->
                                    redisOperations.opsForSet()
                                            .add(CATEGORIES_CACHE_KEY, savedCategory.getName())
                                            .thenReturn(savedCategory))
                            .doOnSuccess(savedCategory -> sendCategoryEvent(savedCategory, null, EventType.CREATED));
                })
                .map(this::toResponseDto);
    }

    @Override
    public Mono<CategoryResponseDto> getCategoryById(Long categoryId) {
        return repository.findById(categoryId)
                .map(this::toResponseDto)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Category not found with id: " + categoryId)));
    }

    @Override
    public Flux<CategoryResponseDto> getAllCategories() {
        return repository.findAll()
                .map(this::toResponseDto);
    }

    @Override
    public Mono<CategoryResponseDto> updateCategory(Long categoryId, CategoryRequestDto requestDto) {
        return repository.findById(categoryId)
                .flatMap(existingCategory -> {
                    // Note: This implementation does not allow changing the parent category.
                    // Changing parentage would require a more complex recursive update of the category's children.
                    String oldName = existingCategory.getName();
                    existingCategory.setName(requestDto.getName());
                    existingCategory.setDescription(requestDto.getDescription());
                    existingCategory.setMetaTitle(requestDto.getMetaTitle());
                    existingCategory.setMetaDescription(requestDto.getMetaDescription());
                    existingCategory.setMetaKeywords(requestDto.getMetaKeywords());
                    existingCategory.setUpdatedAt(LocalDateTime.now());

                    return repository.save(existingCategory)
                            .doOnSuccess(updatedCategory -> sendCategoryEvent(updatedCategory, oldName, EventType.UPDATED))
                            .flatMap(updatedCategory ->
                                    // Fix: remove old name from cache if it has changed
                                    redisOperations.opsForSet().remove(CATEGORIES_CACHE_KEY, oldName)
                                            .then(redisOperations.opsForSet().add(CATEGORIES_CACHE_KEY, updatedCategory.getName()))
                                            .thenReturn(updatedCategory)
                            );
                })
                .map(this::toResponseDto)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Category not found with id: " + categoryId)));
    }

    @Override
    public Mono<Void> deleteCategory(Long categoryId) {
        // Note: This is a simple delete. In a real-world scenario, you might want to prevent
        // deletion if the category has children or products associated with it.
        return repository.findById(categoryId)
                .flatMap(categoryToDelete ->
                        repository.delete(categoryToDelete)
                                // Fix: Also remove the category name from the Redis cache
                                .then(redisOperations.opsForSet().remove(CATEGORIES_CACHE_KEY, categoryToDelete.getName()))
                )
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Category not found with id: " + categoryId)))
                .then();
    }

    private CategoryResponseDto toResponseDto(Category category) {
        CategoryResponseDto dto = new CategoryResponseDto();
        BeanUtils.copyProperties(category, dto);
        return dto;
    }

    private void sendCategoryEvent(Category category, String oldName, EventType eventType) {
        CategoryEventData eventData = CategoryEventData.builder()
                .categoryId(category.getCategoryId())
                .name(category.getName())
                .oldName(oldName)
                .build();

        CategoryEventPayload payload = CategoryEventPayload.builder()
                .data(eventData)
                .eventId(UUID.randomUUID())
                .eventType(eventType.name())
                .eventTimestamp(LocalDateTime.now())
                .build();

        kafkaProducer.sendMessage(payload);
    }
}