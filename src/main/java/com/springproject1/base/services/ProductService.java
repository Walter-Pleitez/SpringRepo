package com.springproject1.base.services;

import com.springproject1.base.models.Product;

import java.util.List;

public interface ProductService {
    public List<Product> findAll();
    public Product findById(Long id);

}
