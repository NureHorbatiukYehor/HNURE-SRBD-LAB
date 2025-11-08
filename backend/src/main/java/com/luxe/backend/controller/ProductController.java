package com.luxe.backend.controller;

import com.luxe.backend.entity.Product;
import com.luxe.backend.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Stack;

@RestController
@RequestMapping("api/products")
public class ProductController {
    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService =  productService;
    }

    @GetMapping
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Integer id){
        Optional<Product> product = productService.getProductById(id);

        if (product.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        else {
            return ResponseEntity.ok(product.get());
        }
    }


    @GetMapping("/lab2")
    public ResponseEntity<List<String>> lab2function(
            @RequestParam("date")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate inputDate
    ) {
        List<String> result = new ArrayList<>();
        try {
            result = productService.mostExpensiveProductInDate(inputDate);
            return ResponseEntity.ok(result);
        } catch (DataAccessException e) {
            return ResponseEntity.notFound()
                    .header("Message", "Product was not ordered in this date")
                    .build();
        }
    }
}
