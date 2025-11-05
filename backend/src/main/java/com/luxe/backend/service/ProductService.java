package com.luxe.backend.service;

import com.luxe.backend.entity.Product;
import com.luxe.backend.interfaces.IProductService;
import com.luxe.backend.interfaces.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService implements IProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }


    @Override
    public Product getProductById(int id) {
        return null;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

}
