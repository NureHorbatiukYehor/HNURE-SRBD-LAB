package com.luxe.backend.entity;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name="customers")
public class Customer {
    protected Customer() {

    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="customer_id")
    private Integer customerId;

    @Column(name="first_name", length = 100)
    private String firstName;

    @Column(name="last_name", length = 100)
    private String lastName;

    private String email;

    @Column(length = 20)
    private String phone;

    @Column(name = "shipping_address")
    private String shippingAddress;

    @OneToMany(mappedBy = "customer")
    private Set<Order> orders;




}
