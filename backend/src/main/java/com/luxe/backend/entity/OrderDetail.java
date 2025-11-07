package com.luxe.backend.entity;

import jakarta.persistence.*;
import org.hibernate.mapping.Join;

import java.math.BigDecimal;

@Entity
@Table(name = "orderdetails")
public class OrderDetail {
    protected OrderDetail() {

    }

    @EmbeddedId
    private OrderDetailId orderDetailId;

    @ManyToOne
    @JoinColumn(name="variant_id")
    private ProductVariant productVariant;

    @ManyToOne
    @JoinColumn(name="order_id")
    private Order order;

    private Integer quantity;

    @Column(name = "unit_price")
    private BigDecimal unitPrice;

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public Integer getQuantity() {
        return quantity;
    }
}
