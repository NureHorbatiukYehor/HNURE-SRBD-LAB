package com.luxe.backend.interfaces;

import com.luxe.backend.entity.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerServiceInterface {
    public Optional<Customer> getCustomerById(int id);
    public List<Customer> getAllCustomers();

}
