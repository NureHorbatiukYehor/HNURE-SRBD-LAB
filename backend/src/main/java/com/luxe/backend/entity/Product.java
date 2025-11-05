package com.luxe.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name="Products")
public class Product {


    public Product() {

    }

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

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getSkuBase() {
        return skuBase;
    }

    public void setSkuBase(String skuBase) {
        this.skuBase = skuBase;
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

    public Category getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Category categoryId) {
        this.categoryId = categoryId;
    }
}
