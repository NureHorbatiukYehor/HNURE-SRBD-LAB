package com.luxe.backend.dto.orders;

import com.luxe.backend.entity.ProductVariant;

import java.util.List;


public class OrderRequest {

    private Integer customerID;

    private List<OrderDetailRequest> items;

    public Integer getCustomerID() {
        return customerID;
    }

    public List<OrderDetailRequest> getItems() {
        return items;
    }
}



