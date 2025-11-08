package com.luxe.backend.entity;

import com.luxe.backend.ENUMS.OrderStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "orders")
public class Order {
    protected Order() {

    }

    public Order(BigDecimal totalAmount, Customer customer, Set<OrderDetail> orderDetails) {
        this.orderDate = LocalDate.now();
        this.orderStatus = OrderStatus.New;
        this.totalAmount = totalAmount;
        this.customer = customer;
        this.orderDetails = orderDetails;
    }

    @Id
    @Column(name = "order_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer orderId;

    @Column(name="order_date")
    private LocalDate orderDate;

    @Column(name="total_amount")
    private BigDecimal totalAmount;

    @Column(name="order_status")
    private OrderStatus orderStatus;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @OneToMany(mappedBy = "order")
    private Set<OrderDetail> orderDetails;

    public Integer getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
}
