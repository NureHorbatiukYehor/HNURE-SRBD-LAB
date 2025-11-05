package com.luxe.backend.entity;

import jakarta.persistence.*;
import org.hibernate.mapping.List;

import java.util.Set;

@Entity
@Table(name="categories")
public class Category {

    @Id
    @Column(name = "category_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer categoryId;

    private String name;

    private String description;

    @OneToMany(mappedBy = "categoryId")
    private Set<Product> products;


    public Category() {

    }
}
