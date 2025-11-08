package com.luxe.backend.service;

import com.luxe.backend.entity.ProductVariant;
import com.luxe.backend.interfaces.repositories.ProductVariantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductVariantService {
    private final ProductVariantRepository productVariantRepository;

    @Autowired
    public ProductVariantService(ProductVariantRepository productVariantRepository) {
        this.productVariantRepository = productVariantRepository;
    }

    public Optional<ProductVariant> getProductVariantById(int id) {
        return productVariantRepository.findById(id);
    }
}
