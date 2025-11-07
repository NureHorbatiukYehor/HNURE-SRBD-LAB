package com.luxe.backend.entity;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name="Products")
public class Product {


    protected Product() {

    }

    @Id
    @Column(name="product_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer productId;

    @Column(name="sku_base", length = 50)
    private String skuBase;

    private String name;

    private String description;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;


    @OneToMany(mappedBy = "product_id")
    private Set<ProductVariant> productVariants;

    public Integer getProductId() {
        return productId;
    }

    public String getSkuBase() {
        return skuBase;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category categoryId) {
        this.category = categoryId;
    }
}
