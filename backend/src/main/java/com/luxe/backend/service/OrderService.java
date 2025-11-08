package com.luxe.backend.service;

import com.luxe.backend.dto.orders.OrderRequest;
import com.luxe.backend.entity.Customer;
import com.luxe.backend.entity.Order;
import com.luxe.backend.entity.Product;
import com.luxe.backend.exceptions.NoSuchCustomerException;
import com.luxe.backend.interfaces.CustomerServiceInterface;
import com.luxe.backend.interfaces.OrderServiceInterface;
import com.luxe.backend.interfaces.ProductServiceInterface;
import com.luxe.backend.interfaces.repositories.CustomerRepository;
import com.luxe.backend.interfaces.repositories.OrderRepository;
import com.luxe.backend.interfaces.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService implements OrderServiceInterface {

    private final OrderRepository orderRepository;
    private final ProductService productService;
    private final CustomerService customerService;

    @Autowired
    public OrderService(OrderRepository orderRepository, ProductService productService, CustomerService customerService) {
        this.orderRepository = orderRepository;
        this.productService = productService;
        this.customerService = customerService;

    }


    @Override
    public Optional<Order> getOrderById(int id) {
        return orderRepository.findById(id);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order addNewOrder(OrderRequest orderRequest) {
//        Customer customer = customerService.getCustomerById(orderRequest.getCustomerID())
//                .orElseThrow(() -> new NoSuchCustomerException("Customer with this Id not exist"));
//

        return null;
    }

    @Override
    public List<Order> getAllOrdersByCustomerId(int id) {
        return orderRepository.findAllByCustomerCustomerId(id);
    }

    @Transactional
    public void callAddProcedure(String productName, Integer customerId, Integer variantId, Integer quantity) {
        orderRepository.callAddOrderProcedure(productName, customerId, variantId, quantity);
    }
}