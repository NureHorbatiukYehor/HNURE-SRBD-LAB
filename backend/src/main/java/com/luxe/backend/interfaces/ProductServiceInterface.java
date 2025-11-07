package com.luxe.backend.interfaces;

import com.luxe.backend.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductServiceInterface
{
    public Optional<Product> getProductById(int id);

    public List<Product> getAllProducts();
}
