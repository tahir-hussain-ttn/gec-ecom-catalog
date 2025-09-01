package com.husain707.reactive.growth.ecom.catalog.admin.controller;

import com.husain707.reactive.growth.ecom.catalog.admin.dto.AttributeSetDto;
import com.husain707.reactive.growth.ecom.catalog.admin.service.AttributeSetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/admin/attribute-sets")
@RequiredArgsConstructor
public class AttributeSetController {

    private final AttributeSetService service;

    @GetMapping
    public Flux<AttributeSetDto> getAllAttributeSets() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<AttributeSetDto>> getAttributeSetById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<AttributeSetDto> createAttributeSet(@RequestBody Mono<AttributeSetDto> attributeSetDtoMono) {
        return service.create(attributeSetDtoMono);
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<AttributeSetDto>> updateAttributeSet(@PathVariable Long id, @RequestBody Mono<AttributeSetDto> attributeSetDtoMono) {
        return service.update(id, attributeSetDtoMono)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteAttributeSet(@PathVariable Long id) {
        return service.delete(id);
    }
}