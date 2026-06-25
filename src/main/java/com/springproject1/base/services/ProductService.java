package com.springproject1.base.services;

import com.springproject1.base.models.Product;
import com.springproject1.base.repositories.ProductRepository;

import java.util.List;
import java.util.stream.Collectors;

//MANEJA LAS TRANSACTIONS LOS REPOSITOREIS DEBEN TENER LOS CONTROLLERS LO MAS SIMPLE POSIBLE
public class ProductService {
    private ProductRepository repository = new ProductRepository();

    public List<Product> findAll(){
        return repository.findAll().stream().map(p -> {
            Double priceImp = p.getPrice() * 1.25d;
            Product newProd = new Product(p.getId(), p.getName(), priceImp.longValue());

            return newProd;
        }).collect(Collectors.toList());
    }
    public Product findById(Long id){
        return repository.findById(id);
    }

}
