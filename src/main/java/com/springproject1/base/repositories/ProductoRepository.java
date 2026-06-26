package com.springproject1.base.repositories;

import com.springproject1.base.models.Product;

import java.util.List;

public interface ProductoRepository {
    List<Product> findAll();
    Product findById(Long id);

}
