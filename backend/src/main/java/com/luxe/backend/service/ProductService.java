package com.luxe.backend.service;

import com.luxe.backend.entity.Product;
import com.luxe.backend.interfaces.repositories.ProductRepository;
import com.luxe.backend.interfaces.ProductServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService implements ProductServiceInterface {

    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }


    @Override
    public Optional<Product> getProductById(int id) {
        return productRepository.findById(id);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<String> mostExpensiveProductInDate(LocalDate date) {
            List<String> result = new ArrayList<>();
            List<Object[]> resultObject = productRepository.mostExpensiveProductInDate(date);

            for (Object[] obj :resultObject) {
                result.add((String) obj[0]);
            }

        return result;
    }

}
