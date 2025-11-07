package com.luxe.backend.entity;

import jakarta.persistence.*;
import org.hibernate.mapping.List;

import java.util.Set;

@Entity
@Table(name="categories")
public class Category {


    protected Category() {

    }

    @Id
    @Column(name = "category_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer categoryId;

    @Column(length = 100)
    private String name;

    private String description;

    @OneToMany(mappedBy = "category")
    private Set<Product> products;

    public Integer getCategoryId() {
        return categoryId;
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
