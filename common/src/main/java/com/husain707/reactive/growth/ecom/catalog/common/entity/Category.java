package com.husain707.reactive.growth.ecom.catalog.common.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("categories")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category implements Persistable<Long> {

    @Transient
    private boolean isNew;

    @Id
    @Column("category_id")
    private Long categoryId;

    private String name;

    @Column("parent_category_id")
    private Long parentCategoryId;

    @Column("parent_category_chain")
    private String parentCategoryChain;

    private Integer level;

    private String description;

    @Column("meta_title")
    private String metaTitle;

    @Column("meta_description")
    private String metaDescription;

    @Column("meta_keywords")
    private String metaKeywords;

    @Column("created_at")
    private LocalDateTime createdAt;

    @Column("updated_at")
    private LocalDateTime updatedAt;

    @Override
    public Long getId() {
        return categoryId;
    }

    @Override
    public boolean isNew() {
        // Use the transient flag to determine if the entity is new.
        return this.isNew || categoryId == null;
    }

    // Use this setter to control the 'isNew' state from your service
    public void setIsNew(boolean isNew) {
        this.isNew = isNew;
    }
}