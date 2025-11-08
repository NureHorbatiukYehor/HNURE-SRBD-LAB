package com.luxe.backend.interfaces.repositories;

import com.luxe.backend.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Integer> {
    public List<Order> findAllByCustomerCustomerId(Integer id);

    @Procedure(procedureName ="add_order")
    void callAddOrderProcedure(
            @Param("p_product_name") String productName,
            @Param("p_customer_id") Integer customerId,
            @Param("p_variant_id") Integer variantId,
            @Param("p_quantity") Integer quantity
    );
}
