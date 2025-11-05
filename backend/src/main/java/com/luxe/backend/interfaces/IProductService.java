package com.luxe.backend.interfaces;

import com.luxe.backend.entity.Product;

import java.util.List;

public interface IProductService
{
    public Product getProductById(int id);

    public List<Product> getAllProducts();
}
