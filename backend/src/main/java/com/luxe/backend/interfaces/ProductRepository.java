package com.luxe.backend.interfaces;

import com.luxe.backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;



public interface ProductRepository extends JpaRepository<Product, Integer> {
}
