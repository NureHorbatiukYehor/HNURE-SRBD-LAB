package com.luxe.backend.controller;

import com.luxe.backend.dto.orders.OrderProcedureHelper;
import com.luxe.backend.entity.Order;
import com.luxe.backend.service.OrderService;
import com.luxe.backend.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.xml.crypto.Data;

@RestController
@RequestMapping("api/orders")
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService =  orderService;
    }

    @PostMapping
    public ResponseEntity<Order> procedureHolder(
            @RequestBody OrderProcedureHelper orderProcedureHelper
            ) {
        try {
            orderService.callAddProcedure(
                    orderProcedureHelper.getProductName(),
                    orderProcedureHelper.getCustomerId(),
                    orderProcedureHelper.getVariantId(),
                    orderProcedureHelper.getQuantity());
                return ResponseEntity.ok().build();
        } catch (DataAccessException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

}
