package com.luxe.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name="Products")
public class Product {

    @Id
    @Column(name="product_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer productId;

    @Column(name="sku_base")
    private String skuBase;

    private String name;

    private String description;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category categoryId;

    public Product() {

    }


}
