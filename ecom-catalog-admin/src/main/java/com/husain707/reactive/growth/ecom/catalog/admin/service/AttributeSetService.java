package com.husain707.reactive.growth.ecom.catalog.admin.service;

import com.husain707.reactive.growth.ecom.catalog.admin.dto.AttributeSetDto;
import com.husain707.reactive.growth.ecom.catalog.admin.mapper.AttributeSetMapper;
import com.husain707.reactive.growth.ecom.catalog.admin.repository.AttributeSetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AttributeSetService {

    private final AttributeSetRepository repository;

    public Flux<AttributeSetDto> findAll() {
        return repository.findAll()
                .map(AttributeSetMapper::toDto);
    }

    public Mono<AttributeSetDto> findById(Long id) {
        return repository.findById(id)
                .map(AttributeSetMapper::toDto);
    }

    public Mono<AttributeSetDto> create(Mono<AttributeSetDto> attributeSetDtoMono) {
        return attributeSetDtoMono
                .map(AttributeSetMapper::toEntity)
                .flatMap(repository::save)
                .map(AttributeSetMapper::toDto);
    }

    public Mono<AttributeSetDto> update(Long id, Mono<AttributeSetDto> attributeSetDtoMono) {
        return repository.findById(id)
                .flatMap(existing -> attributeSetDtoMono.map(AttributeSetMapper::toEntity)
                        .doOnNext(entity -> entity.setAttributeSetId(id)))
                .flatMap(repository::save)
                .map(AttributeSetMapper::toDto);
    }

    public Mono<Void> delete(Long id) {
        return repository.deleteById(id);
    }
}