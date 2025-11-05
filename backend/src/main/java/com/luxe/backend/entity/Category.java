package com.luxe.backend.entity;

import jakarta.persistence.*;
import org.hibernate.mapping.List;

import java.util.Set;

@Entity
@Table(name="categories")
public class Category {


    public Category() {

    }

    @Id
    @Column(name = "category_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer categoryId;

    private String name;

    private String description;

    @OneToMany(mappedBy = "categoryId")
    private Set<Product> products;

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
