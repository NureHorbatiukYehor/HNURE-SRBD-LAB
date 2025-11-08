package com.luxe.backend.dto.orders;

public class OrderDetailRequest {
    private Integer productVariantId;
    private Integer quantity;

    public Integer getProductVariantId() {
        return productVariantId;
    }

    public Integer getQuantity() {
        return quantity;
    }
}
