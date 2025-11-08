package com.luxe.backend.interfaces;


import com.luxe.backend.dto.orders.OrderRequest;
import com.luxe.backend.entity.Customer;
import com.luxe.backend.entity.Order;
import com.luxe.backend.entity.Product;

import java.util.List;
import java.util.Optional;

public interface OrderServiceInterface {
    public Optional<Order> getOrderById(int id);

    public List<Order> getAllOrders();

    public Order addNewOrder(OrderRequest orderRequest);

    public List<Order> getAllOrdersByCustomerId(int id);
}
