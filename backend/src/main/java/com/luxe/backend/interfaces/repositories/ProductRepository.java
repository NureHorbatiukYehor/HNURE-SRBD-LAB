package com.luxe.backend.interfaces.repositories;

import com.luxe.backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;


public interface ProductRepository extends JpaRepository<Product, Integer> {
    @Query(value = "SELECT * FROM most_expensive_product_in_date(:date)", nativeQuery = true)
    public List<Object[]> mostExpensiveProductInDate(@Param("date") LocalDate date);
}
